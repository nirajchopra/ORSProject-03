package in.co.rays.project_3.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import in.co.rays.project_3.dto.BaseDTO;
import in.co.rays.project_3.dto.FlightBookingDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.model.FlightBookingModelInt;
import in.co.rays.project_3.model.ModelFactory;
import in.co.rays.project_3.util.DataUtility;
import in.co.rays.project_3.util.DataValidator;
import in.co.rays.project_3.util.PropertyReader;
import in.co.rays.project_3.util.ServletUtility;


@WebServlet(name = "FlightBookingCtl", urlPatterns = { "/ctl/FlightBookingCtl" })
public class FlightBookingCtl extends BaseCtl{
	
	private static final long serialVersionUID = 1L;
	private static Logger log = Logger.getLogger(FlightBookingCtl.class);

	protected boolean validate(HttpServletRequest request) {
		boolean pass = true;
		if (DataValidator.isNull(request.getParameter("passengerName"))) {
			request.setAttribute("passengerName", PropertyReader.getValue("error.require", "passengerName"));
			pass = false;
		} else if (!DataValidator.isName(request.getParameter("passengerName"))) {
			request.setAttribute("passengerName", "passengerName must contain alphabets only");
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("flightName"))) {
			request.setAttribute("flightName", PropertyReader.getValue("error.require", "flightName"));
			pass = false;
		} 
		if (DataValidator.isNull(request.getParameter("seatNumber"))) {
			request.setAttribute("seatNumber", PropertyReader.getValue("error.require", "seatNumber"));
			pass = false;
		}
		if (DataValidator.isNull(request.getParameter("ticketPrice"))) {
			request.setAttribute("ticketPrice", PropertyReader.getValue("error.require", "ticketPrice"));
			pass = false;
		} else if (!DataValidator.isDouble(request.getParameter("ticketPrice"))) {
			request.setAttribute("ticketPrice", "flightName must contain integers only");
			pass = false;
		}
		return pass;
	}

	protected BaseDTO populateDTO(HttpServletRequest request) {
		FlightBookingDTO dto = new FlightBookingDTO();
		dto.setPassengerName(request.getParameter("passengerName"));
		dto.setFlightName(request.getParameter("flightName"));
		dto.setSeatNumber(request.getParameter("seatNumber"));
		dto.setTicketPrice(DataUtility.getDouble(request.getParameter("ticketPrice")));
		

		populateBean(dto, request);
		return dto;
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		String op = request.getParameter("operation");
		long id = DataUtility.getLong(request.getParameter("id"));
		FlightBookingModelInt model = ModelFactory.getInstance().getFlightBookingModel();
		if (id > 0 || op != null) {
			FlightBookingDTO dto;
			try {
				dto = model.findByPK(id);
				ServletUtility.setDto(dto, request);

			} catch (ApplicationException e) {
				log.error(e);
				ServletUtility.handleException(e, request, response);
				return;
			}

		}
		ServletUtility.forward(getView(), request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {

		String op = request.getParameter("operation");
		long id = DataUtility.getLong(request.getParameter("id"));

		FlightBookingModelInt model = ModelFactory.getInstance().getFlightBookingModel();

		if (OP_SAVE.equalsIgnoreCase(op) || OP_UPDATE.equalsIgnoreCase(op)) {

			FlightBookingDTO dto = (FlightBookingDTO) populateDTO(request);

			try {
				if (id > 0) {
					dto.setId(id);
					model.update(dto);
					ServletUtility.setDto(dto, request);

					ServletUtility.setSuccessMessage("Record Successfully Updated", request);

				} else {
					System.out.println("college add" + dto + "id...." + id);
					// long pk
					model.add(dto);
					ServletUtility.setSuccessMessage("Record Successfully Saved", request);
				}
			//	
			} catch (ApplicationException e) {
				e.printStackTrace();
				log.error(e);
				ServletUtility.handleException(e, request, response);
				return;
			} catch (DuplicateRecordException e) {
				ServletUtility.setDto(dto, request);
				ServletUtility.setErrorMessage("PassengerName Already Exists", request);
			}
		} else if (OP_RESET.equalsIgnoreCase(op)) {
			ServletUtility.redirect(ORSView.FLIGHT_BOOKING_CTL, request, response);
			return;
		} else if (OP_CANCEL.equalsIgnoreCase(op)) {

			ServletUtility.redirect(ORSView.FLIGHT_BOOKING_LIST_CTL, request, response);
			return;

		}
		ServletUtility.forward(getView(), request, response);
	}

	@Override
	protected String getView() {
		// TODO Auto-generated method stub
		return ORSView.FLIGHT_BOOKING_VIEW;
	}

}
