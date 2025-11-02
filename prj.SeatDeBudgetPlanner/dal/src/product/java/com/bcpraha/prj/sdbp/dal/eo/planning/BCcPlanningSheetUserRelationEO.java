package com.bcpraha.prj.sdbp.dal.eo.planning;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetUserRelationEO}
 * </p>
 * <p>
 * Description: Planning sheet user relation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 4:10 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetUserRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PS_USER_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PS_USER_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PS_USER_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetUserRelationId;

	@Nullable(BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Nullable(BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_FAVOURITE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_FAVOURITE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_FAVOURITE_NULLABLE)
	private boolean favourite;

	@Nullable(BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_LAST_VISITED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_LAST_VISITED_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.IS_LAST_VISITED_NULLABLE)
	private boolean lastVisited;

	@Type(type = BCcDateTimeUserType.PATH)
	@Nullable(BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.LAST_VISIT_DATE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.LAST_VISIT_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_USER_RELATION_ENTITY.LAST_VISIT_DATE_NULLABLE)
	private Date lastVisitDate;

	/**
	 * Constructs {@link BCcPlanningSheetUserRelationEO}
	 */
	public BCcPlanningSheetUserRelationEO() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetUserRelationId();
	}

	/**
	 * @return the planningSheetUserRelationId
	 */
	public BCcDataId getPlanningSheetUserRelationId() {
		return planningSheetUserRelationId;
	}

	/**
	 * Gets identifier of the planning sheet
	 *
	 * @return identifier of the planning sheet
	 */
	public BCcDataId getPlanningSheetId() {
		if (planningSheet == null) {
			return null;
		}
		else {
			return planningSheet.getPlanningSheetId();
		}
	}

	/**
	 * @return the planningSheet
	 */
	public BCcPlanningSheetEO getPlanningSheet() {
		return planningSheet;
	}

	/**
	 * @param aPlanningSheet the planningSheet to set
	 */
	public void setPlanningSheet(BCcPlanningSheetEO aPlanningSheet) {
		planningSheet = aPlanningSheet;
	}

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	public BCcDataId getUserId() {
		if (user == null) {
			return null;
		}
		else {
			return user.getUserId();
		}
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the favourite
	 */
	public boolean isFavourite() {
		return favourite;
	}

	/**
	 * @param aFavourite the favourite to set
	 */
	public void setFavourite(boolean aFavourite) {
		favourite = aFavourite;
	}

	/**
	 * @return the lastVisited
	 */
	public boolean isLastVisited() {
		return lastVisited;
	}

	/**
	 * @param aLastVisited the lastVisited to set
	 */
	public void setLastVisited(boolean aLastVisited) {
		lastVisited = aLastVisited;
	}

	/**
	 * @return the lastVisitDate
	 */
	public Date getLastVisitDate() {
		return lastVisitDate;
	}

	/**
	 * @param aLastVisitDate the lastVisitDate to set
	 */
	public void setLastVisitDate(Date aLastVisitDate) {
		lastVisitDate = aLastVisitDate;
	}

}
