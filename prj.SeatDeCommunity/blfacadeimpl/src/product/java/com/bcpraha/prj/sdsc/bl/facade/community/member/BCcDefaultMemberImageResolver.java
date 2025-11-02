package com.bcpraha.prj.sdsc.bl.facade.community.member;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.bl.common.resource.BCnSystemImageType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcSystemImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcDefaultMemberImageResolver}
 * </p>
 * <p>
 * Description: The default member image resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 13. 12. 2016 15:43:43
 */
@Component
public class BCcDefaultMemberImageResolver {

	@Autowired
	private BCiDaoManager daoManager;

	private Map<BCnSystemImageType, BCcDataId> systemImageTypeMap;

	/**
	 * Resolves the default image for the member
	 *
	 * @param aMemberEO member EO
	 * @return the default image for the member
	 */
	public BCcDataId resolveDefaultMemberImageId(BCcMemberEO aMemberEO) {
		return resolveDefaultMemberImageId(aMemberEO.getUser());
	}

	/**
	 * Resolves the default image for the user
	 *
	 * @param aUserEO user EO
	 * @return the default image for the member
	 */
	public BCcDataId resolveDefaultMemberImageId(BCcUserEO aUserEO) {

		BCnSystemImageType systemImageType = resolveMemberImageType(aUserEO);

		Map<BCnSystemImageType, BCcDataId> locSystemImageTypeMap = getSystemImageTypeMap();
		return locSystemImageTypeMap.get(systemImageType);
	}

	/**
	 * Resolves the default image type for the member
	 *
	 * @param aUserEO the user
	 * @return the default image type
	 */
	private BCnSystemImageType resolveMemberImageType(BCcUserEO aUserEO) {

		BCnSalutationType salutationType = aUserEO.getSalutationType();

		if (BCsObjectUtils.objectsEqual(salutationType, BCnSalutationType.MRS)
				|| BCsObjectUtils.objectsEqual(salutationType, BCnSalutationType.MS)) {
			return BCnSystemImageType.FEMALE_DEFAULT_IMAGE;
		}
		else {
			return BCnSystemImageType.MALE_DEFAULT_IMAGE;
		}
	}

	/**
	 * @return the systemImageTypeMap
	 */
	private synchronized Map<BCnSystemImageType, BCcDataId> getSystemImageTypeMap() {

		if (systemImageTypeMap == null) {
			BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

			List<BCcSystemImageEO> systemImageList = resourceDAO.getSystemImageList(
					BCnSystemImageType.MALE_DEFAULT_IMAGE,
					BCnSystemImageType.FEMALE_DEFAULT_IMAGE);

			systemImageTypeMap = systemImageList.stream()
					.collect(Collectors.toMap(BCcSystemImageEO::getSystemImageType, item -> item.getImage().getImageId()));
		}

		return systemImageTypeMap;
	}

}
