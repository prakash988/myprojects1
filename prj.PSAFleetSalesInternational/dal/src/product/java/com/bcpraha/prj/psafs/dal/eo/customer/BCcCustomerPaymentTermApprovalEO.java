package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcPaymentTermApprovalTypeVersionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermApprovalEO}
 * </p>
 * <p>
 * Description: Customer payment term approval EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.04.2023 10:35
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermApprovalEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermApprovalId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.CUSTOMER_PAYMENT_TERM_APPROVAL_CODE_LENGTH)
	private String customerPaymentTermApprovalCode;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_APPROVAL_ENTITY.PAYMENT_TERM_APPROVAL_TYPE_VERSION_ID_NULLABLE)
	private BCcPaymentTermApprovalTypeVersionEO paymentTermApprovalTypeVersion;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_EO.CUSTOMER_PAYMENT_TERM_APPROVAL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerPaymentTermApprovalItemEO> customerPaymentTermApprovalItemCollection = new ArrayList<>();

	/**
	 * {@link BCcCustomerPaymentTermApprovalEO}
	 */
	public BCcCustomerPaymentTermApprovalEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermApprovalId();
	}

	/**
	 * Gets customer payment term approval id.
	 *
	 * @return the customer payment term approval id
	 */
	public BCcDataId getCustomerPaymentTermApprovalId() {
		return customerPaymentTermApprovalId;
	}

	/**
	 * Gets customer payment term approval code.
	 *
	 * @return the customer payment term approval code
	 */
	public String getCustomerPaymentTermApprovalCode() {
		return customerPaymentTermApprovalCode;
	}

	/**
	 * Sets customer payment term approval code.
	 *
	 * @param aCustomerPaymentTermApprovalCode the customer payment term approval code
	 */
	public void setCustomerPaymentTermApprovalCode(String aCustomerPaymentTermApprovalCode) {
		customerPaymentTermApprovalCode = aCustomerPaymentTermApprovalCode;
	}

	/**
	 * Gets payment term approval type version.
	 *
	 * @return the payment term approval type version
	 */
	public BCcPaymentTermApprovalTypeVersionEO getPaymentTermApprovalTypeVersion() {
		return paymentTermApprovalTypeVersion;
	}

	/**
	 * Sets payment term approval type version.
	 *
	 * @param aPaymentTermApprovalTypeVersion the payment term approval type version
	 */
	public void setPaymentTermApprovalTypeVersion(BCcPaymentTermApprovalTypeVersionEO aPaymentTermApprovalTypeVersion) {
		paymentTermApprovalTypeVersion = aPaymentTermApprovalTypeVersion;
	}

	/**
	 * @return customer payment term approval item collection
	 */
	public Collection<BCcCustomerPaymentTermApprovalItemEO> getCustomerPaymentTermApprovalItemCollection() {
		return customerPaymentTermApprovalItemCollection;
	}
}
