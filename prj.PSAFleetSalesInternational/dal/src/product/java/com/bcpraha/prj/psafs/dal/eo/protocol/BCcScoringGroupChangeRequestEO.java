package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupChangeRequestStateEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcScoringGroupChangeRequestEO}
 * </p>
 * <p>
 * Description: Scoring group change request
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 9:29
 */
@Entity
@Table(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SEQUENCE_NAME)
})
public class BCcScoringGroupChangeRequestEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_CHANGE_REQUEST_ID_NULLABLE, unique = true)
	private BCcDataId scoringGroupChangeRequestId;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.SCORING_GROUP_ID_NULLABLE)
	private BCcScoringGroupEO scoringGroup;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CAR_MODEL_SET_ID_NULLABLE)
	private BCcCarModelSetEO carModelSet;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.STATE_NULLABLE)
	@Type(type = BCcScoringGroupChangeRequestStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.STATE_NULLABLE)
	private BCnScoringGroupChangeRequestState state;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_SCORING_GROUP_CHANGE_REQUEST_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.SCORING_GROUP_CHANGE_REQUEST_CAR_MODEL_EO.SCORING_GROUP_CHANGE_REQUEST, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcScoringGroupChangeRequestCarModelEO> scoringGroupChangeRequestCarModelCollection = new ArrayList<>();

	/**
	 * {@link BCcScoringGroupChangeRequestEO}
	 */
	public BCcScoringGroupChangeRequestEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getScoringGroupChangeRequestId();
	}

	/**
	 * Gets scoring group change request id.
	 *
	 * @return the scoring group change request id
	 */
	public BCcDataId getScoringGroupChangeRequestId() {
		return scoringGroupChangeRequestId;
	}

	/**
	 * Gets scoring group.
	 *
	 * @return the scoring group
	 */
	public BCcScoringGroupEO getScoringGroup() {
		return scoringGroup;
	}

	/**
	 * Sets scoring group.
	 *
	 * @param aScoringGroup the scoring group
	 */
	public void setScoringGroup(BCcScoringGroupEO aScoringGroup) {
		scoringGroup = aScoringGroup;
	}

	/**
	 * Gets car model set.
	 *
	 * @return the car model set
	 */
	public BCcCarModelSetEO getCarModelSet() {
		return carModelSet;
	}

	/**
	 * Sets car model set.
	 *
	 * @param aCarModelSet the car model set
	 */
	public void setCarModelSet(BCcCarModelSetEO aCarModelSet) {
		carModelSet = aCarModelSet;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	public BCnScoringGroupChangeRequestState getState() {
		return state;
	}

	/**
	 * Sets state.
	 *
	 * @param aState the state
	 */
	public void setState(BCnScoringGroupChangeRequestState aState) {
		state = aState;
	}

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return scoring group change request car model collection
	 */
	public Collection<BCcScoringGroupChangeRequestCarModelEO> getScoringGroupChangeRequestCarModelCollection() {
		return scoringGroupChangeRequestCarModelCollection;
	}
}
