package com.bcpraha.prj.sdsc.bl.core.competition;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcCommonCompetitionSecurityResolver}
 * </p>
 * <p>
 * Description: Competition security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.08.2017 14:33
 */
public abstract class BCcCommonCompetitionSecurityResolver<T extends BCiSecurityAction> extends BCcCommonSecurityResolver<T> {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	/**
	 * Resolves whether there is possible to view competition page
	 *
	 * @param aSessionUser Core session
	 * @param aSecurityAction the security action
	 * @param aCompetitionId Identifier of the competition
	 * @param aSalesmanId Identifier of the salesman
	 * @param aAcceptedAgreement Indicates whether the agreement has to be accepted or not
	 * @param aAcceptedParticipation Indicates whether the competition participation has to be
	 * 		accepted or not
	 * @param aMasterCompetition Indicates whether the competition is master or not
	 * @param aSlaveCompetition Indicates whether the competition is slave or not
	 * @param aCompetitionTypes Array of supported competition types
	 * @param aCompetitionFeature competition feature
	 * @param aWritableAccess Indicates whether the action is read only or write
	 * @return <code>true</code> if the the user action is allowed; otherwise <code>false</code>
	 */
	protected BCnPermissionLevel resolveCompetitionPermissionLevel(
			BCiSessionUser aSessionUser,
			T aSecurityAction,
			BCcDataId aCompetitionId,
			BCcDataId aSalesmanId,
			Boolean aAcceptedAgreement,
			Boolean aAcceptedParticipation,
			Boolean aMasterCompetition,
			Boolean aSlaveCompetition,
			BCnCompetitionType[] aCompetitionTypes,
			BCnCompetitionFeature aCompetitionFeature,
			boolean aWritableAccess) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, aSecurityAction);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcCompetitionEO competitionEO = null;
		if (aCompetitionId != null) {
			BCiCompetitionProvider provider = competitionProviders.getProvider(aCompetitionId);
			boolean competitionAccessible = provider.resolveIsCompetitionAccessible(aSessionUser);
			if (!competitionAccessible) {
				return BCnPermissionLevel.HIDDEN;
			}

			BCnCompetitionType competitionType = provider.getCompetitionType();

			if ((aCompetitionTypes != null) && (aCompetitionTypes.length > 0)) {
				boolean supported = false;
				for (BCnCompetitionType locCompetitionType : aCompetitionTypes) {
					if (BCsObjectUtils.objectsEqual(competitionType, locCompetitionType)) {
						supported = true;
						break;
					}
				}

				if (!supported) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			if (aCompetitionFeature != null) {
				List<BCnCompetitionFeature> competitionFeatureList = provider.getCompetitionFeatureList();
				boolean supportedFeature = competitionFeatureList.contains(aCompetitionFeature);

				if (!supportedFeature) {
					return BCnPermissionLevel.HIDDEN;
				}
			}

			BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
			competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

			if (aMasterCompetition != null || aSlaveCompetition != null) {

				if (aMasterCompetition != null) {
					if (competitionEO.getSlaveCompetitionCollection().isEmpty()) {
						if (aMasterCompetition) {
							return BCnPermissionLevel.HIDDEN;
						}
					}
					else {
						if (!aMasterCompetition) {
							return BCnPermissionLevel.HIDDEN;
						}
					}
				}

				if (aSlaveCompetition != null) {
					BCcCompetitionEO masterCompetitionEO = competitionEO.getMasterCompetition();

					if (masterCompetitionEO != null) {
						if (!aSlaveCompetition) {
							return BCnPermissionLevel.HIDDEN;
						}
					}
					else {
						if (aSlaveCompetition) {
							return BCnPermissionLevel.HIDDEN;
						}
					}
				}
			}
		}

		BCcSalesmanEO salesmanEO = null;
		if (aSalesmanId != null) {
			BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
			salesmanEO = salesmanDAO.findSalesman(aSalesmanId);
		}

		BCnSecurityAccessType competitionAccess = BCsCompetitionSecurityUtils.validateCompetitionAccess(
				getDaoManager(),
				aSessionUser,
				competitionEO,
				salesmanEO,
				aAcceptedAgreement,
				aAcceptedParticipation);

		permissionLevel = resolvePermissionLevel(competitionAccess, aWritableAccess);
		return permissionLevel;
	}
}
