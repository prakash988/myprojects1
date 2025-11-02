package com.bcpraha.prj.hdsm.dal.dao.anfrage;

import java.util.List;


import org.springframework.stereotype.Repository;


import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEmailBenachrichtEO;

/**
 * <p>
 * Title: {@link BCcAnfrageEmailDAO}
 * </p>
 * <p>
 * Description: Kulanz DAL methods for email data handling
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 13:00
 */

@Repository
public class BCcAnfrageEmailDAO implements BCiAnfrageEmailDAO {
	@Override
	public void insertKulanzEmailEntity(BCcKulanzEmailBenachrichtEO aEmailEntity) {

	}

	@Override
	public void deleteOldKulanzEmailEntity(String aEmail, BCcKulanzEO aKulanz) {

	}

	@Override
	public List<BCcKulanzEmailBenachrichtEO> getKulanzEmailBenachrichtigungList(String aEmail) {
		return null;
	}

	@Override
	public void deleteKulanzEmailNotification(String aEmail) {

	}

	@Override
	public void clear() {

	}

	@Override
	public void flush() {

	}
//	@Override
//	public void insertKulanzEmailEntity(final BCcKulanzEmailBenachrichtEO aEmailEntity) {
//		this.getHibernateTemplate().save(aEmailEntity);
//	}
//
//	@Override
//	public void deleteOldKulanzEmailEntity(final String aEmail, final BCcKulanzEO aKulanz) {
//		String hql = "delete from {h-schema}" + BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ENTITY_NAME + " where "
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ__NAME + " = :"
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ__NAME + " AND "
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME + " = :"
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME;
//		this.currentSession().createSQLQuery(hql).setLong(
//				BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ID_KULANZ__NAME,
//				aKulanz.getIdKulanz()).setString(
//				BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME,
//				aEmail).executeUpdate();
//	}
//
//	@Override
//	public List<BCcKulanzEmailBenachrichtEO> getKulanzEmailBenachrichtigungList(final String aEmail) {
//		DetachedCriteria criteria = DetachedCriteria.forClass(BCcKulanzEmailBenachrichtEO.class);
//		criteria.createAlias(BCcgEOMetadata.KULANZ_EMAIL_BENACHRICHT_EO.KULANZ, BCsEOAliases.KULANZ_ALIAS);
//
//		criteria.add(Restrictions.eq(BCcgEOMetadata.KULANZ_EMAIL_BENACHRICHT_EO.EMAIL, aEmail));
//
//		List<BCcKulanzEmailBenachrichtEO> result = this.findAll(criteria);
//		return result;
//	}
//
//	@Override
//	public void deleteKulanzEmailNotification(final String aEmail) {
//		String hql = "delete from {h-schema}" + BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.ENTITY_NAME + " where "
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME + " = :"
//				+ BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME;
//		this.currentSession().createSQLQuery(hql).setString(
//				BCcgDbMetadata.KULANZ_EMAIL_BENACHRICHT_ENTITY.EMAIL__NAME,
//				aEmail).executeUpdate();
//	}
}
