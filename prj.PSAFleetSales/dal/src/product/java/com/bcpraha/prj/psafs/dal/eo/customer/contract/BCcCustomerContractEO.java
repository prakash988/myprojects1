package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.customer.BCcCustomerContractAdvertisingSubsidyTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractEO}
 * </p>
 * <p>
 * Description: Customer contract EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONTRACT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_NULLABLE, unique = true)
	private BCcDataId customerContractId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_ENTITY.LAST_CONTRACT_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_ENTITY.LAST_CONTRACT_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.LAST_CONTRACT_HISTORY_ID_NULLABLE)
	private BCcCustomerContractHistoryEO lastCustomerContractHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_ENTITY.FOLLOW_UP_CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_ENTITY.FOLLOW_UP_CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.FOLLOW_UP_CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO followUpContract;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_SUBSIDIARIES_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_SUBSIDIARIES_NULLABLE)
	private boolean isCertificateSubsidiaries;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_EMPLOYEE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.CERTIFICATE_EMPLOYEE_NULLABLE)
	private boolean isCertificateEmployee;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.APPENDIX_A_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.APPENDIX_A_NULLABLE)
	private boolean isAppendixA;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.COMMENT_NULLABLE)
	private String comment;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.INTERNAL_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.INTERNAL_COMMENT_NULLABLE)
	private String internalComment;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	private boolean isAdvertisingSubsidySupported;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_ENTITY.DEALER_NUMBER_FOR_CUSTOMER_LENGTH)
	private String dealerNumberForCustomer;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.MAX_EMPLOYEE_CERTIFICATES_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.MAX_EMPLOYEE_CERTIFICATES_NULLABLE)
	private Integer maxEmployeeCertificates;

	@Type(type = BCcCustomerContractAdvertisingSubsidyTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_TYPE_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_TYPE_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_ENTITY.ADVERTISING_SUBSIDY_TYPE_LENGTH)
	private BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType;

	@Column(name = BCcgMetadata.DCU_CONTRACT_ENTITY.GLOBAL_ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ENTITY.GLOBAL_ADVERTISING_SUBSIDY_NULLABLE)
	private BigDecimal globalAdvertisingSubsidy;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CUSTOMER_CONTRACT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_HISTORY_EO.CREATE_DATE)
	private final Collection<BCcCustomerContractHistoryEO> customerContractHistoryCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.CUSTOMER_CONTRACT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_PERIOD_EO.VALID_SINCE + " DESC")
	private final List<BCcCustomerContractPeriodEO> customerContractPeriodCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_ADVERTISING_SUBSIDY_EO.CUSTOMER_CONTRACT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_ADVERTISING_SUBSIDY_EO.APPLICATION_FROM)
	private final List<BCcCustomerContractAdvertisingSubsidyEO> customerContractAdvertisingSubsidyCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_EO.CUSTOMER_CONTRACT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATE_EO.CERTIFICATE_NUMBER)
	private final List<BCcCustomerContractEmployeeCertificateEO> customerContractEmployeeCertificateCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerContractEO}
	 */
	public BCcCustomerContractEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractId();
	}

	/**
	 * @return the customerContractId
	 */
	public BCcDataId getCustomerContractId() {
		return customerContractId;
	}

	/**
	 * @return the lastCustomerContractHistory
	 */
	public BCcCustomerContractHistoryEO getLastCustomerContractHistory() {
		return lastCustomerContractHistory;
	}

	/**
	 * @param aLastCustomerContractHistory the lastCustomerContractHistory to set
	 */
	public void setLastCustomerContractHistory(BCcCustomerContractHistoryEO aLastCustomerContractHistory) {
		lastCustomerContractHistory = aLastCustomerContractHistory;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the identifier of the customer
	 */
	public BCcDataId getCustomerId() {
		if (customer == null) {
			return null;
		}
		else {
			return customer.getCustomerId();
		}
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the followUpContract
	 */
	public BCcCustomerContractEO getFollowUpContract() {
		return followUpContract;
	}

	/**
	 * @param aFollowUpContract the followUpContract to set
	 */
	public void setFollowUpContract(BCcCustomerContractEO aFollowUpContract) {
		followUpContract = aFollowUpContract;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince to set
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the isCertificateSubsidiaries
	 */
	public boolean isCertificateSubsidiaries() {
		return isCertificateSubsidiaries;
	}

	/**
	 * @param aIsCertificateSubsidiaries the isCertificateSubsidiaries to set
	 */
	public void setCertificateSubsidiaries(boolean aIsCertificateSubsidiaries) {
		isCertificateSubsidiaries = aIsCertificateSubsidiaries;
	}

	/**
	 * @return the isCertificateEmployee
	 */
	public boolean isCertificateEmployee() {
		return isCertificateEmployee;
	}

	/**
	 * @param aIsCertificateEmployee the isCertificateEmployee to set
	 */
	public void setCertificateEmployee(boolean aIsCertificateEmployee) {
		isCertificateEmployee = aIsCertificateEmployee;
	}

	/**
	 * @return the isAppendixA
	 */
	public boolean isAppendixA() {
		return isAppendixA;
	}

	/**
	 * @param aIsAppendixA the isAppendixA to set
	 */
	public void setAppendixA(boolean aIsAppendixA) {
		isAppendixA = aIsAppendixA;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

	/**
	 * @param aComment the comment to set
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	/**
	 * @return the internalComment
	 */
	public String getInternalComment() {
		return internalComment;
	}

	/**
	 * @param aInternalComment the internalComment to set
	 */
	public void setInternalComment(String aInternalComment) {
		internalComment = aInternalComment;
	}

	/**
	 * @return the isAdvertisingSubsidySupported
	 */
	public boolean isAdvertisingSubsidySupported() {
		return isAdvertisingSubsidySupported;
	}

	/**
	 * @param aIsAdvertisingSubsidySupported the isAdversingSubsidy to set
	 */
	public void setAdvertisingSubsidySupported(boolean aIsAdvertisingSubsidySupported) {
		isAdvertisingSubsidySupported = aIsAdvertisingSubsidySupported;
	}

	/**
	 * @return the dealerNumberForCustomer
	 */
	public String getDealerNumberForCustomer() {
		return dealerNumberForCustomer;
	}

	/**
	 * @param aDealerNumberForCustomer the dealerNumberForCustomer to set
	 */
	public void setDealerNumberForCustomer(String aDealerNumberForCustomer) {
		dealerNumberForCustomer = aDealerNumberForCustomer;
	}

	/**
	 * @return the advertisingSubsidyType
	 */
	public BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType() {
		return advertisingSubsidyType;
	}

	/**
	 * @param aAdvertisingSubsidyType the advertisingSubsidyType to set
	 */
	public void setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType aAdvertisingSubsidyType) {
		advertisingSubsidyType = aAdvertisingSubsidyType;
	}

	/**
	 * @return the globalAdvertisingSubsidy
	 */
	public BigDecimal getGlobalAdvertisingSubsidy() {
		return globalAdvertisingSubsidy;
	}

	/**
	 * @param aGlobalAdvertisingSubsidy the globalAdvertisingSubsidy to set
	 */
	public void setGlobalAdvertisingSubsidy(BigDecimal aGlobalAdvertisingSubsidy) {
		globalAdvertisingSubsidy = aGlobalAdvertisingSubsidy;
	}

	/**
	 * @return the maxEmployeeCertificates
	 */
	public Integer getMaxEmployeeCertificates() {
		return maxEmployeeCertificates;
	}

	/**
	 * @param aMaxEmployeeCertificates the maxEmployeeCertificates to set
	 */
	public void setMaxEmployeeCertificates(Integer aMaxEmployeeCertificates) {
		maxEmployeeCertificates = aMaxEmployeeCertificates;
	}

	/**
	 * @return the customerContractHistoryCollection
	 */
	public Collection<BCcCustomerContractHistoryEO> getCustomerContractHistoryCollection() {
		return customerContractHistoryCollection;
	}

	/**
	 * @return the customerContractPeriodCollection
	 */
	public List<BCcCustomerContractPeriodEO> getCustomerContractPeriodCollection() {
		return customerContractPeriodCollection;
	}

	/**
	 * @return the customerContractAdvertisingSubsidyCollection
	 */
	public List<BCcCustomerContractAdvertisingSubsidyEO> getCustomerContractAdvertisingSubsidyCollection() {
		return customerContractAdvertisingSubsidyCollection;
	}

	/**
	 * @return the customerContractEmployeeCertificateCollection
	 */
	public List<BCcCustomerContractEmployeeCertificateEO> getCustomerContractEmployeeCertificateCollection() {
		return customerContractEmployeeCertificateCollection;
	}

	/**
	 * @return the last customer contract period
	 */
	public BCcCustomerContractPeriodEO getFirstCustomerContractPeriod() {

		BCcCustomerContractPeriodEO firstCustomerContractPeriodEO = null;

		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
			if (firstCustomerContractPeriodEO == null) {
				firstCustomerContractPeriodEO = customerContractPeriodEO;
			}
			else {
				if (firstCustomerContractPeriodEO.getValidSince().after(customerContractPeriodEO.getValidSince())) {
					firstCustomerContractPeriodEO = customerContractPeriodEO;
				}
			}
		}
		return firstCustomerContractPeriodEO;
	}

	/**
	 * @return the last customer contract period
	 */
	public BCcCustomerContractPeriodEO getLastCustomerContractPeriod() {

		BCcCustomerContractPeriodEO lastCustomerContractPeriodEO = null;

		for (BCcCustomerContractPeriodEO customerContractPeriodEO : customerContractPeriodCollection) {
			if (lastCustomerContractPeriodEO == null) {
				lastCustomerContractPeriodEO = customerContractPeriodEO;
			}
			else {
				if (lastCustomerContractPeriodEO.getValidSince().before(customerContractPeriodEO.getValidSince())) {
					lastCustomerContractPeriodEO = customerContractPeriodEO;
				}
			}
		}
		return lastCustomerContractPeriodEO;
	}

}
