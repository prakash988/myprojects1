package com.bcpraha.prj.sdsc.dal.eo.competition;

import java.util.ArrayList;
import java.util.Collection;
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
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcCompetitionTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCompetitionEO}</p>
 * <p>Description: Competition EO</p>
 * <p>Copyright: Copyright (c) 2011 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2938 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DSC_COMPETITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_COMPETITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_COMPETITION_ENTITY.SEQUENCE_NAME)
})
public abstract class BCcCompetitionEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_COMPETITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_NULLABLE, unique = true)
	private BCcDataId competitionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_COMPETITION_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_COMPETITION_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_COMPETITION_ENTITY.MASTER_COMPETITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_COMPETITION_ENTITY.MASTER_COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.MASTER_COMPETITION_ID_NULLABLE)
	private BCcCompetitionEO masterCompetition;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_NAME_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_NAME_LENGTH)
	private String competitionName;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_SHORT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_SHORT_NAME_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_SHORT_NAME_LENGTH)
	private String competitionShortName;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_CODE_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_CODE_LENGTH)
	private String competitionCode;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_COMMENT_NULLABLE)
	private String competitionComment;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_TYPE_NULLABLE, length = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_TYPE_LENGTH)
	@Type(type = BCcCompetitionTypeEnumUserType.PATH)
	private BCnCompetitionType competitionType;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.DISPLAY_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.DISPLAY_START_DATE_NULLABLE)
	private Date displaySince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.DISPLAY_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.DISPLAY_END_DATE_NULLABLE)
	private Date displayUntil;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.EVALUATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.EVALUATION_START_DATE_NULLABLE)
	private Date evaluationSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.EVALUATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.EVALUATION_END_DATE_NULLABLE)
	private Date evaluationUntil;

	@Column(name = BCcgMetadata.DSC_COMPETITION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_COMPETITION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.COMPETITION_EO.MASTER_COMPETITION, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.COMPETITION_EO.SORT_ORDER)
	private final Collection<BCcCompetitionEO> slaveCompetitionCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.COMPETITION_OVERVIEW_EO.COMPETITION, fetch = FetchType.LAZY)
	private final Collection<BCcCompetitionOverviewEO> competitionOverviewCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCompetitionEO}
	 */
	public BCcCompetitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCompetitionId();
	}

	/**
	 * @return the competitionId
	 */
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the masterCompetition
	 */
	public BCcCompetitionEO getMasterCompetition() {
		return masterCompetition;
	}

	/**
	 * @param aMasterCompetition the masterCompetition to set
	 */
	public void setMasterCompetition(BCcCompetitionEO aMasterCompetition) {
		masterCompetition = aMasterCompetition;
	}

	/**
	 * @return the competitionName
	 */
	public String getCompetitionName() {
		return competitionName;
	}

	/**
	 * @param aCompetitionName the competitionName to set
	 */
	public void setCompetitionName(String aCompetitionName) {
		competitionName = aCompetitionName;
	}

	/**
	 * @return the competitionShortName
	 */
	public String getCompetitionShortName() {
		return competitionShortName;
	}

	/**
	 * @param aCompetitionShortName the competitionShortName to set
	 */
	public void setCompetitionShortName(String aCompetitionShortName) {
		competitionShortName = aCompetitionShortName;
	}

	/**
	 * @return the competitionCode
	 */
	public String getCompetitionCode() {
		return competitionCode;
	}

	/**
	 * @param aCompetitionCode the competitionCode to set
	 */
	public void setCompetitionCode(String aCompetitionCode) {
		competitionCode = aCompetitionCode;
	}

	/**
	 * @return the competitionComment
	 */
	public String getCompetitionComment() {
		return competitionComment;
	}

	/**
	 * @param aCompetitionComment the competitionComment to set
	 */
	public void setCompetitionComment(String aCompetitionComment) {
		competitionComment = aCompetitionComment;
	}

	/**
	 * @return the competitionType
	 */
	public BCnCompetitionType getCompetitionType() {
		return competitionType;
	}

	/**
	 * @param aCompetitionType the competitionType to set
	 */
	public void setCompetitionType(BCnCompetitionType aCompetitionType) {
		competitionType = aCompetitionType;
	}

	/**
	 * Getter for property 'displaySince'.
	 *
	 * @return Value for property 'displaySince'.
	 */
	public Date getDisplaySince() {
		return displaySince;
	}

	/**
	 * Setter for property 'displaySince'.
	 *
	 * @param aDisplaySince Value to set for property 'displaySince'.
	 */
	public void setDisplaySince(Date aDisplaySince) {
		displaySince = aDisplaySince;
	}

	/**
	 * Getter for property 'displayUntil'.
	 *
	 * @return Value for property 'displayUntil'.
	 */
	public Date getDisplayUntil() {
		return displayUntil;
	}

	/**
	 * Setter for property 'displayUntil'.
	 *
	 * @param aDisplayUntil Value to set for property 'displayUntil'.
	 */
	public void setDisplayUntil(Date aDisplayUntil) {
		displayUntil = aDisplayUntil;
	}

	/**
	 * Getter for property 'evaluationSince'.
	 *
	 * @return Value for property 'evaluationSince'.
	 */
	public Date getEvaluationSince() {
		return evaluationSince;
	}

	/**
	 * Setter for property 'evaluationSince'.
	 *
	 * @param aEvaluationSince Value to set for property 'evaluationSince'.
	 */
	public void setEvaluationSince(Date aEvaluationSince) {
		evaluationSince = aEvaluationSince;
	}

	/**
	 * Getter for property 'evaluationUntil'.
	 *
	 * @return Value for property 'evaluationUntil'.
	 */
	public Date getEvaluationUntil() {
		return evaluationUntil;
	}

	/**
	 * Setter for property 'evaluationUntil'.
	 *
	 * @param aEvaluationUntil Value to set for property 'evaluationUntil'.
	 */
	public void setEvaluationUntil(Date aEvaluationUntil) {
		evaluationUntil = aEvaluationUntil;
	}

	/**
	 * @return the evaluationActive
	 */
	public boolean isEvaluationActive() {
		Date locCurrentDate = BCsDateTimeUtils.createCurrentDate();
		if ((evaluationSince != null) && (locCurrentDate.before(evaluationSince))) {
			return false;
		}
		if ((evaluationUntil != null) && (locCurrentDate.after(evaluationUntil))) {
			return false;
		}

		return true;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the slaveCompetitionCollection
	 */
	public Collection<BCcCompetitionEO> getSlaveCompetitionCollection() {
		return slaveCompetitionCollection;
	}

	/**
	 * @return the competitionOverviewCollection
	 */
	public Collection<BCcCompetitionOverviewEO> getCompetitionOverviewCollection() {
		return competitionOverviewCollection;
	}

}
