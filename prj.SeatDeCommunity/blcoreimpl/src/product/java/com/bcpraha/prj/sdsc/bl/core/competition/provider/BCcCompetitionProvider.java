package com.bcpraha.prj.sdsc.bl.core.competition.provider;

import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCcCompetitionProperties;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionProperties;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;

/**
 * <p>
 * Title: {@link BCcCompetitionProvider}
 * </p>
 * <p>
 * Description: Competition provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2864 $
 * @date 15.1.2011 23:52:25
 */
public abstract class BCcCompetitionProvider<CompetitionEO extends BCcCompetitionEO> implements
		BCiCompetitionProvider {

	@Autowired
	private BCiDaoManager daoManager;

	private final BCcDataId competitionId;

	private BCcDataId departmentId;
	private BCnCompetitionType competitionType;
	private Date displayStartDate;
	private Date displayEndDate;
	private Date evaluationStartDate;
	private Date evaluationEndDate;

	/**
	 * Constructs {@link BCcCompetitionProvider}
	 *
	 * @param aCompetitionId Identifier of the competition
	 */
	public BCcCompetitionProvider(BCcDataId aCompetitionId) {
		super();
		competitionId = aCompetitionId;
	}

	/**
	 * Initializes sales competition provider
	 */
	@PostConstruct
	protected void initialize() {
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(competitionId, LockMode.NONE);

		departmentId = competitionEO.getDepartmentId();
		competitionType = competitionEO.getCompetitionType();
		displayStartDate = competitionEO.getDisplaySince();
		displayEndDate = competitionEO.getDisplayUntil();
		evaluationStartDate = competitionEO.getEvaluationSince();
		evaluationEndDate = competitionEO.getEvaluationUntil();

		BCnCompetitionType[] supportedCompetitionTypes = getSupportedCompetitionTypes();
		boolean competitionTypeFound = false;
		for (BCnCompetitionType supportedCompetitionType : supportedCompetitionTypes) {
			if (BCsObjectUtils.objectsEqual(competitionType, supportedCompetitionType)) {
				competitionTypeFound = true;
				break;
			}
		}

		if (!competitionTypeFound) {
			throw new IllegalStateException("The provider doesn't support the competition type [" + competitionType + "]!");
		}

		CompetitionEO reloadedCompetitionEO = competitionDAO.getCompetition(getCompetitionDomainClass(), competitionId, LockMode.NONE);

		initializeProvider(reloadedCompetitionEO);
	}

	@Override
	public final BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public final BCnCompetitionType getCompetitionType() {
		return competitionType;
	}

	@Override
	public List<BCnCompetitionFeature> getCompetitionFeatureList() {
		return Collections.emptyList();
	}

	@Override
	public BCiCompetitionProperties getCompetitionProperties() {
		return BCcCompetitionProperties.DEFAULT;
	}

	@Override
	public final boolean resolveIsEvaluationActive() {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if ((evaluationStartDate != null) && (currentDate.before(evaluationStartDate))) {
			return false;
		}
		if ((evaluationEndDate != null) && (currentDate.after(evaluationEndDate))) {
			return false;
		}

		return true;
	}

	@Override
	public final boolean resolveIsEvaluationOver() {
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		return currentDate.after(evaluationEndDate);
	}

	@Override
	public boolean resolveIsCompetitionAccessible(BCiSessionUser aSessionUser) {
		BCnApplicationModule applicationModule = aSessionUser.getCurrentApplicationModule();
		BCnCompetitionGroupType competitionGroupType = competitionType.getCompetitionGroupType();

		if (!BCsObjectUtils.objectsEqual(aSessionUser.getCurrentDepartmentId(), departmentId)) {
			return false;
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if ((displayStartDate != null) && (currentDate.before(displayStartDate))) {
			return false;
		}
		if ((displayEndDate != null) && (currentDate.after(displayEndDate))) {
			return false;
		}

		if (BCnApplicationModule.SALESMAN.equals(applicationModule)) {
			if (BCnCompetitionGroupType.SALESMAN_COMPETITION.equals(competitionGroupType)) {
				return true;
			}
		}
		else if (BCnApplicationModule.DEALER.equals(applicationModule)) {
			if (BCnCompetitionGroupType.DEALER_COMPETITION.equals(competitionGroupType)) {
				return true;
			}
		}
		else if (BCnApplicationModule.JOB.equals(applicationModule)) {
			return true;
		}
		else if (BCnApplicationModule.COMMUNITY.equals(applicationModule)) {
			return true;
		}
		else {
			throw new IllegalStateException("Unknown application module [" + applicationModule + "]!");
		}

		return false;
	}

	/**
	 * Resolves if data is valid for competition department
	 *
	 * @param aDepartmentDependentEO data
	 * @return <code>true</code> when the department is valid; otherwise <code>false</code>
	 */
	protected boolean resolveIsDepartmentDependentDataValid(BCiDepartmentDependentEO aDepartmentDependentEO) {
		return BCsObjectUtils.objectsEqual(departmentId, aDepartmentDependentEO.getDepartmentId());
	}

	/**
	 * Gets array of supported competition types for the provider
	 *
	 * @return array of supported competition types
	 */
	protected abstract BCnCompetitionType[] getSupportedCompetitionTypes();

	/**
	 * Initialize providers
	 *
	 * @param aCompetitionEO Competition EO
	 */
	protected abstract void initializeProvider(CompetitionEO aCompetitionEO);

	/* Supportive services */

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets domain class for the competition EO
	 *
	 * @return domain class for the competition EO
	 */
	protected abstract Class<CompetitionEO> getCompetitionDomainClass();

}
