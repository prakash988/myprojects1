package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetCommentEO}
 * </p>
 * <p>
 * Description: Planning sheet comment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 4:24 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PS_COMMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_COMMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_COMMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetCommentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_COMMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PS_COMMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PS_COMMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PS_COMMENT_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetCommentId;

	@Nullable(BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Column(name = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_COMMENT_ENTITY.PLANNING_SHEET_COMMENT_NULLABLE)
	@Lob
	private String comment;

	/**
	 * Constructs {@link BCcPlanningSheetCommentEO}
	 */
	public BCcPlanningSheetCommentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetCommentId();
	}

	/**
	 * @return the planningSheetCommentId
	 */
	public BCcDataId getPlanningSheetCommentId() {
		return planningSheetCommentId;
	}

	/**
	 * @return the planningSheetId
	 */
	@Transient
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
	 * @return comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment comment
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}
}
