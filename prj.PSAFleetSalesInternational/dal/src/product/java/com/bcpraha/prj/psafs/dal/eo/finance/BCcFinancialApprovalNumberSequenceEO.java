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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalNumberSequenceEO}
 * </p>
 * <p>
 * Description: Financial approval number sequence
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.07.2022 15:08
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalNumberSequenceEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalNumberSequenceId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_TYPE_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_TYPE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_TYPE_NUMBER_NULLABLE)
	private Integer nextFinancialApprovalTypeNumber;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_NUMBER_NULLABLE)
	private Integer nextFinancialApprovalNumber;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_AUTHORIZATION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_AUTHORIZATION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_NUMBER_SEQUENCE_ENTITY.NEXT_FINANCIAL_APPROVAL_AUTHORIZATION_NUMBER_NULLABLE)
	private Integer nextFinancialApprovalAuthorizationNumber;

	/**
	 * Constructs {@link BCcFinancialApprovalNumberSequenceEO}
	 */
	public BCcFinancialApprovalNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalNumberSequenceId();
	}

	/**
	 * @return bonus number sequence id
	 */
	public BCcDataId getFinancialApprovalNumberSequenceId() {
		return financialApprovalNumberSequenceId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return next bonus number
	 */
	public Integer getNextFinancialApprovalTypeNumber() {
		return nextFinancialApprovalTypeNumber;
	}

	/**
	 * @param aNextFinancialApproval next bonus number
	 */
	public void setNextFinancialApprovalTypeNumber(Integer aNextFinancialApproval) {
		nextFinancialApprovalTypeNumber = aNextFinancialApproval;
	}

	/**
	 * @return the nextFinancialApprovalNumber
	 */
	public Integer getNextFinancialApprovalNumber() {
		return nextFinancialApprovalNumber;
	}

	/**
	 * @param aNextFinancialApprovalNumber the nextFinancialApprovalNumber
	 */
	public void setNextFinancialApprovalNumber(Integer aNextFinancialApprovalNumber) {
		nextFinancialApprovalNumber = aNextFinancialApprovalNumber;
	}

	/**
	 * @return the nextFinancialApprovalAuthorizationNumber
	 */
	public Integer getNextFinancialApprovalAuthorizationNumber() {
		return nextFinancialApprovalAuthorizationNumber;
	}

	/**
	 * @param aNextFinancialApprovalAuthorizationNumber the nextFinancialApprovalAuthorizationNumber
	 */
	public void setNextFinancialApprovalAuthorizationNumber(Integer aNextFinancialApprovalAuthorizationNumber) {
		nextFinancialApprovalAuthorizationNumber = aNextFinancialApprovalAuthorizationNumber;
	}
}
