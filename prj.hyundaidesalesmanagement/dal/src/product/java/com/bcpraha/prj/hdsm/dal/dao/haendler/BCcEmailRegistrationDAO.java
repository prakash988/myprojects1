package com.bcpraha.prj.hdsm.dal.dao.haendler;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.bl.common.haendler.BCnEmailRegistrationType;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcEmailRegistrationTypEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcEmailRegistrationDAO}
 * </p>
 * <p>
 * Description: BCcEmailRegistrationDAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 13:36
 */
@Repository
public class BCcEmailRegistrationDAO extends BCcCommonDAO implements BCiEmailRegistrationDAO {

	@Override
	public BCcEmailRegistrationEO getEmailRegistration(Long aEmailRegistrationId) {
		return resolveData(BCcEmailRegistrationEO.class, aEmailRegistrationId);
	}

	@Override
	public BCcEmailRegistrationEO insertEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO) {
		return insertData(aEmailRegistrationEO, true);
	}

	@Override
	public void updateEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO) {

		updateData(aEmailRegistrationEO);
	}

	@Override
	public List<BCcEmailRegistrationEO> getHaendlerEmailRegistration(Long aIdHaendler) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcEmailRegistrationEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.EMAIL_REGISTRATION_EO.ID_HAENDLER, aIdHaendler));
		criteria.addOrder(Order.asc(BCcgEOMetadata.EMAIL_REGISTRATION_EO.EMAIL));
		return findAll(criteria);
	}

	@Override
	public List<String> getHaendlerEmailRegistrationEmail(Long aIdHaendler) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcEmailRegistrationEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.EMAIL_REGISTRATION_EO.ID_HAENDLER, aIdHaendler));

		// select
		criteria.setProjection(Projections.property(BCcgEOMetadata.EMAIL_REGISTRATION_EO.EMAIL));

		return findAll(criteria);
	}

	@Override
	public List<String> getHaendlerEmailRegistrationGruppeEmail(Long aIdHaendler, int aJahr) {

		String idHaendlerCondition = aIdHaendler != null ? "hihg.idHaendlerAlsHauptStatistik = :idH AND " : "";

		String hql = "SELECT DISTINCT r.email "
				+ "FROM BCcHaendlerInHaendlerGruppeEO hihg "
				+ "INNER JOIN BCcEmailRegistrationEO r ON (hihg.idHaendler = r.idHaendler)"
				+ "WHERE " + idHaendlerCondition
				+ " hihg.jahr = :jahr ";
		Query<String> query = this.currentSession().createQuery(hql, String.class);
		query.setParameter("jahr", aJahr);
		if (aIdHaendler != null) {
			query.setParameter("idH", aIdHaendler);
		}

		return query.list();
	}

	@Override
	public void deleteEmailRegistration(BCcEmailRegistrationEO aEmailRegistrationEO) {

		deleteData(aEmailRegistrationEO);
	}

	@Override
	public BCcEmailRegistrationTypEO getEmailRegistrationTypByCode(BCnEmailRegistrationType type) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcEmailRegistrationTypEO.class);
		criteria.add(Restrictions.eq(BCcgEOMetadata.EMAIL_REGISTRATION_TYP_EO.CODE, type.getItemCode()));
		return findUniqueResult(criteria);
	}
}