package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.community.BCcCommunityActivityTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcActivityEO}
 * </p>
 * <p>
 * Description: Activity EO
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
 * @date 29. 11. 2016 15:49:07
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_ACTIVITY_ENTITY.SEQUENCE_NAME)
})
public abstract class BCcActivityEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_ACTIVITY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_ID_NULLABLE, unique = true)
	private BCcDataId activityId;

	@Nullable(BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_TYPE_NULLABLE)
	@Type(type = BCcCommunityActivityTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_TYPE_NULLABLE)
	private BCnCommunityActivityType activityType;

	@Nullable(BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_BY_FIELD_NAME, nullable = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_BY_NULLABLE)
	private BCcUserEO activityBy;

	@Nullable(BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_AT_NULLABLE)
	private Date activityAt;

	@Nullable(BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCM_ACTIVITY_ENTITY.ACTIVITY_DESCRIPTION_NULLABLE)
	private String activityDescription;

	/**
	 * Constructs {@link BCcActivityEO}
	 */
	public BCcActivityEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getActivityId();
	}

	/**
	 * @return the activityId
	 */
	public BCcDataId getActivityId() {
		return activityId;
	}

	/**
	 * @return the activityType
	 */
	public BCnCommunityActivityType getActivityType() {
		return activityType;
	}

	/**
	 * @param aActivityType the activityType to set
	 */
	public void setActivityType(BCnCommunityActivityType aActivityType) {
		activityType = aActivityType;
	}

	/**
	 * @return the activityBy
	 */
	public BCcUserEO getActivityBy() {
		return activityBy;
	}

	/**
	 * @param aActivityBy the activityBy to set
	 */
	public void setActivityBy(BCcUserEO aActivityBy) {
		activityBy = aActivityBy;
	}

	/**
	 * @return the activityAt
	 */
	public Date getActivityAt() {
		return activityAt;
	}

	/**
	 * @param aActivityAt the activityAt to set
	 */
	public void setActivityAt(Date aActivityAt) {
		activityAt = aActivityAt;
	}

	/**
	 * @return the activityDescription
	 */
	public String getActivityDescription() {
		return activityDescription;
	}

	/**
	 * @param aActivityDescription the activityDescription to set
	 */
	public void setActivityDescription(String aActivityDescription) {
		activityDescription = aActivityDescription;
	}

}
