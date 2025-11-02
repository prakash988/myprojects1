package com.bcpraha.prj.hdsm.dal.dao.system;

import static com.bcpraha.common.hibernate.criterion.BCsCriteriaUtils.resolvePropertyName;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;

import com.bcpraha.prj.hdsm.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.hdsm.dal.eo.system.BCcUserSystemMessageEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcSystemDAO}
 * </p>
 * <p>
 * Description: System DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky, Stefan Felber
 * @version $Rev: 4630 $
 * @date 10.2.2013 14:49:45
 */
@Repository
public class BCcSystemDAO extends BCcCommonDAO implements BCiSystemDAO {

	@Override
	public BCcSystemMessageEO getSystemMessage(Long aSystemMessageId) {
		BCcSystemMessageEO systemMessageEO = resolveData(BCcSystemMessageEO.class, aSystemMessageId);
		return systemMessageEO;
	}

	@Override
	public BCcUserSystemMessageEO findUserSystemMessage(Long aSystemMessageId, Long aIdBenutzer) {
		DetachedCriteria criteria = DetachedCriteria.forClass(BCcUserSystemMessageEO.class, "usm");
		criteria.createAlias(resolvePropertyName("usm", BCcgEOMetadata.USER_SYSTEM_MESSAGE_EO.SYSTEM_MESSAGE), "sm");
		criteria.createAlias(resolvePropertyName("usm", BCcgEOMetadata.USER_SYSTEM_MESSAGE_EO.USER), "u");

		criteria.add(Restrictions.eq(resolvePropertyName("sm", BCcgEOMetadata.SYSTEM_MESSAGE_EO.SYSTEM_MESSAGE_ID), aSystemMessageId));
		criteria.add(Restrictions.eq(resolvePropertyName("u", BCcgEOMetadata.BENUTZER_EO.ID_BENUTZER), aIdBenutzer));

		BCcUserSystemMessageEO userSystemMessageEO = findUniqueByCriteria(BCcUserSystemMessageEO.class, false, criteria);
		return userSystemMessageEO;
	}

	@Override
	public List<BCcSystemMessageEO> getSystemMessageList(Long aMandantId, Boolean aActive) {

		DetachedCriteria criteria = DetachedCriteria.forClass(BCcSystemMessageEO.class, "sm");

		if (aActive != null) {
			criteria.add(Restrictions.eq(resolvePropertyName("sm", BCcgEOMetadata.SYSTEM_MESSAGE_EO.ACTIVE), aActive));
		}

		List<BCcSystemMessageEO> recordList = findAll(criteria);
		return recordList;
	}

	@Override
	public BCcUserSystemMessageEO insertUserSystemMessage(BCcUserSystemMessageEO aBenutzerSystemMessageEO) {
		BCcUserSystemMessageEO userSystemMessageEO = insertData(aBenutzerSystemMessageEO, true);
		return userSystemMessageEO;
	}

	@Override
	public void deleteUserSystemMessage(BCcUserSystemMessageEO aUserSystemMessageEO) {
		deleteData(aUserSystemMessageEO);
	}

}
