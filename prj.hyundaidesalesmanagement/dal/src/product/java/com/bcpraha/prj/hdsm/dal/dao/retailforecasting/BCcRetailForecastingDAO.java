package com.bcpraha.prj.hdsm.dal.dao.retailforecasting;

import java.util.List;

import javax.management.Query;

import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.grid.BCiGridConfigFieldTO;
import com.bcpraha.common.spring.orm.hibernate.BCcAbstractCommonQueryDslDAO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdBenutzerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.admin.BCcgdDistriktITO;
import com.bcpraha.prj.hdsm.common.to.session.BCcgdPortletInfoOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdNachrichtTO;
import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonQueryDslDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcSsoBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcgBenutzerEOMetadata;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcgSsoBenutzerEOMetadata;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.hibernate.HibernateQuery;
import com.querydsl.jpa.sql.JPASQLQuery;

/**
 * <p>
 * Title: {@link BCcRetailForecastingDAO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 05.10.2020 11:48
 */

@Repository
public class BCcRetailForecastingDAO extends BCcCommonQueryDslDAO implements BCiRetailForecastingDAO {

	@Override
	public BCcSsoBenutzerEO findSsoBenutzer(String aSsoBenutzerUniqueId) {
		var benutzer = BCcgSsoBenutzerEOMetadata.ssoBenutzer;
		HibernateQuery<BCcSsoBenutzerEO> query = createDetachedQueryFrom(benutzer);

		//FirstOfDefault example
		query.where(benutzer.ssoUserName.eq(aSsoBenutzerUniqueId));

		var result = findUniqueByQuery(query, false);

		var querya = createDetachedQuery();

		//Constructor Fill of List of DTOs example
		var query2 = query.select(Projections.constructor(
				BCcgdDistriktITO.class,
				benutzer.nachName,
				benutzer.idSsoBenutzerName,
				benutzer.changeTimestamp))
				.from(benutzer)
				.orderBy(benutzer.nachName.asc());

		var result2 = findAll(query2);

		//var result2 = query.where(benutzer.ssoUserName.eq(aSsoBenutzerUniqueId)).fetchOne();
		return result;
	}
}
