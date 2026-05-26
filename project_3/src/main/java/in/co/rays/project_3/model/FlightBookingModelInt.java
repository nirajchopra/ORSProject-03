package in.co.rays.project_3.model;

import java.util.List;

import in.co.rays.project_3.dto.FlightBookingDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;

public interface FlightBookingModelInt {

	public long add(FlightBookingDTO dto) throws ApplicationException, DuplicateRecordException;

	public void delete(FlightBookingDTO dto) throws ApplicationException;

	public void update(FlightBookingDTO dto) throws ApplicationException, DuplicateRecordException;

	public List list() throws ApplicationException;

	public List list(int pageNo, int pageSize) throws ApplicationException;

	public List search(FlightBookingDTO dto) throws ApplicationException;

	public List search(FlightBookingDTO dto, int pageNo, int pageSize) throws ApplicationException;

	public FlightBookingDTO findByPK(long pk) throws ApplicationException;

	public FlightBookingDTO fingByPassengerName(String passengerName) throws ApplicationException;

}
