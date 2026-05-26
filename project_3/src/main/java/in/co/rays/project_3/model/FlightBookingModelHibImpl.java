package in.co.rays.project_3.model;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

import in.co.rays.project_3.dto.FlightBookingDTO;
import in.co.rays.project_3.exception.ApplicationException;
import in.co.rays.project_3.exception.DuplicateRecordException;
import in.co.rays.project_3.util.HibDataSource;

public class FlightBookingModelHibImpl implements FlightBookingModelInt {

	@Override
	public long add(FlightBookingDTO dto) throws ApplicationException, DuplicateRecordException {
		Session session = null;
		Transaction tx = null;
//		ProductDTO duplicateProductName = fingByName(dto.getProductName());
//		if (duplicateProductName != null) {
//			throw new DuplicateRecordException("product name already exist");
//		}
		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.save(dto);
			tx.commit();
		} catch (HibernateException e) {
			e.printStackTrace();
			if (tx != null) {
				tx.rollback();

			}
			throw new ApplicationException("Exception in FlightBooking Add " + e.getMessage());
		} finally {
			session.close();
		}
		return dto.getId();
	}

	@Override
	public void delete(FlightBookingDTO dto) throws ApplicationException {
		Session session = null;
		Transaction tx = null;
		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();
			session.delete(dto);
			tx.commit();

		} catch (HibernateException e) {
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in FlightBooking Delete" + e.getMessage());
		} finally {
			session.close();
		}

	}

	@Override
	public void update(FlightBookingDTO dto) throws ApplicationException, DuplicateRecordException {
		Session session = null;
		Transaction tx = null;

		try {
			session = HibDataSource.getSession();
			tx = session.beginTransaction();

			session.saveOrUpdate(dto);
			tx.commit();

		} catch (HibernateException e) {
			e.printStackTrace();
			if (tx != null) {
				tx.rollback();
			}
			throw new ApplicationException("Exception in FlightBooking update" + e.getMessage());
		} finally {
			session.close();
		}

	}

	@Override
	public List list() throws ApplicationException {
		return list(0, 0);
	}

	@Override
	public List list(int pageNo, int pageSize) throws ApplicationException {
		Session session = null;
		List list = null;
		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(FlightBookingDTO.class);
			if (pageSize > 0) {
				pageNo = ((pageNo - 1) * pageSize) + 1;
				criteria.setFirstResult(pageNo);
				criteria.setMaxResults(pageSize);
			}
			list = criteria.list();

		} catch (HibernateException e) {

			throw new ApplicationException("Exception : Exception in  FlightBooking list");
		} finally {
			session.close();
		}

		return list;
	}

	@Override
	public List search(FlightBookingDTO dto) throws ApplicationException {
		return search(dto, 0, 0);

	}

	@Override
	public List search(FlightBookingDTO dto, int pageNo, int pageSize) throws ApplicationException {
		Session session = null;
		List list = null;
		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(FlightBookingDTO.class);
			if (dto != null) {
				if (dto.getId() != null && dto.getId() > 0) {
					criteria.add(Restrictions.eq("id", dto.getId()));

				}
				if (dto.getPassengerName() != null && dto.getPassengerName().length() > 0) {
					criteria.add(Restrictions.like("passengerName", dto.getPassengerName() + "%"));
				}
				if (dto.getFlightName() != null && dto.getFlightName().length() > 0) {
					criteria.add(Restrictions.like("flightName", dto.getFlightName() + "%"));
				}
				if (dto.getSeatNumber() != null && dto.getSeatNumber().length() > 0) {
					criteria.add(Restrictions.like("seatNumber", dto.getSeatNumber() + "%"));
				}

				if (dto.getTicketPrice() > 0) {
					criteria.add(Restrictions.like("ticketPrice", dto.getTicketPrice() + "%"));
				}

			}
			if (pageSize > 0) {
				criteria.setFirstResult((pageNo - 1) * pageSize);
				criteria.setMaxResults(pageSize);

			}
			list = criteria.list();
		} catch (HibernateException e) {
			e.printStackTrace();
			throw new ApplicationException("Exception in FlightBooking search");
		} finally {
			session.close();
		}
		return list;
	}

	@Override
	public FlightBookingDTO findByPK(long pk) throws ApplicationException {
		Session session = null;
		FlightBookingDTO dto = null;
		try {
			session = HibDataSource.getSession();

			dto = (FlightBookingDTO) session.get(FlightBookingDTO.class, pk);
			System.out.println(dto);
		} catch (HibernateException e) {

			throw new ApplicationException("Exception : Exception in getting FlightBooking by pk");
		} finally {
			session.close();
		}
		System.out.println("++++" + dto);
		return dto;
	}

	@Override
	public FlightBookingDTO fingByPassengerName(String passengerName) throws ApplicationException {
		Session session = null;
		FlightBookingDTO dto = null;
		try {
			session = HibDataSource.getSession();
			Criteria criteria = session.createCriteria(FlightBookingDTO.class);
			criteria.add(Restrictions.eq("passengerName", passengerName));
			List list = criteria.list();
			if (list.size() == 1) {
				dto = (FlightBookingDTO) list.get(0);
			}
		} catch (HibernateException e) {

			throw new ApplicationException("Exception in getting PassengerName by Login " + e.getMessage());

		} finally {
			session.close();
		}
		return dto;
	}

}
