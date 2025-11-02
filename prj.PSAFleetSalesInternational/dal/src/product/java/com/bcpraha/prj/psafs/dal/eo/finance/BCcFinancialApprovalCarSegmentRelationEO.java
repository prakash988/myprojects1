package com.bcpraha.prj.psafs.dal.eo.finance;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalCarSegmentRelationEO}
 * </p>
 * <p>
 * Description: teh financial approval car segment relation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 20.07.2022 21:45
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalCarSegmentRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalCarSegmentRelationId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_ID_NULLABLE)
	private BCcFinancialApprovalEO financialApproval;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_CAR_SEGMENT_RELATION_ENTITY.FINANCIAL_APPROVAL_CAR_SEGMENT_ID_NULLABLE)
	private BCcFinancialApprovalCarSegmentEO financialApprovalCarSegment;

	/**
	 * Constructs {@link BCcFinancialApprovalCarSegmentRelationEO}
	 */
	public BCcFinancialApprovalCarSegmentRelationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalCarSegmentRelationId();
	}

	/**
	 * @return the financial approval car segment relation identifier
	 */
	public BCcDataId getFinancialApprovalCarSegmentRelationId() {
		return financialApprovalCarSegmentRelationId;
	}

	/**
	 * @return the financialApproval
	 */
	public BCcFinancialApprovalEO getFinancialApproval() {
		return financialApproval;
	}

	/**
	 * @param aFinancialApproval the financialApproval
	 */
	public void setFinancialApproval(BCcFinancialApprovalEO aFinancialApproval) {
		financialApproval = aFinancialApproval;
	}

	/**
	 * @return the financialApprovalCarSegment
	 */
	public BCcFinancialApprovalCarSegmentEO getFinancialApprovalCarSegment() {
		return financialApprovalCarSegment;
	}

	/**
	 * @param aFinancialApprovalCarSegment the financialApprovalCarSegment
	 */
	public void setFinancialApprovalCarSegment(BCcFinancialApprovalCarSegmentEO aFinancialApprovalCarSegment) {
		financialApprovalCarSegment = aFinancialApprovalCarSegment;
	}

}
