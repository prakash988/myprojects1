package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.math.BigDecimal;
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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPresaleRegistrationEO}
 * </p>
 * <p>
 * Description: Presale registration EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2790 $
 * @date 23.2.2016 10:04:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SEQUENCE_NAME)
})
public class BCcPresaleRegistrationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.PRESALE_REGISTRATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.PRESALE_REGISTRATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.PRESALE_REGISTRATION_ID_NULLABLE, unique = true)
	private BCcDataId presaleRegistrationId;

	@ManyToOne(optional = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SALESMAN_ID_NULLABLE, fetch = FetchType.EAGER)
	@JoinColumn(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.REGISTRATION_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.REGISTRATION_DATE_NULLABLE)
	private Date registrationDate;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_NAME_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_NAME_LENGTH)
	private String customerName;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CUSTOMER_CATEGORY_LENGTH)
	private String customerCategoryCode;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_CODE_LENGTH)
	private String carModelCode;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_MODEL_NAME_LENGTH)
	private String carModelName;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_EQUIPMENT_LINE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_EQUIPMENT_LINE_NAME_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_EQUIPMENT_LINE_NAME_LENGTH)
	private String carEquipmentLineName;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_GEARBOX_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_GEARBOX_NAME_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_GEARBOX_NAME_LENGTH)
	private String carGearboxName;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_ENGINE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_ENGINE_NAME_NULLABLE, length = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.CAR_ENGINE_NAME_LENGTH)
	private String carEngineName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.ORDER_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.ORDER_DATE_NULLABLE)
	private Date orderDate;

	@Column(name = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.UPE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRESALE_REGISTRATION_ENTITY.UPE_NULLABLE)
	private BigDecimal upe;

	/**
	 * Constructs {@link BCcPresaleRegistrationEO}
	 */
	public BCcPresaleRegistrationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPresaleRegistrationId();
	}

	/**
	 * @return the presaleRegistrationId
	 */
	public BCcDataId getPresaleRegistrationId() {
		return presaleRegistrationId;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
		}
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @param aRegistrationDate the registrationDate to set
	 */
	public void setRegistrationDate(Date aRegistrationDate) {
		registrationDate = aRegistrationDate;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param aCustomerName the customerName to set
	 */
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	/**
	 * @return the customerCategoryCode
	 */
	public String getCustomerCategoryCode() {
		return customerCategoryCode;
	}

	/**
	 * @param aCustomerCategoryCode the customerCategoryCode to set
	 */
	public void setCustomerCategoryCode(String aCustomerCategoryCode) {
		customerCategoryCode = aCustomerCategoryCode;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	public void setCarModelCode(String aCarModelCode) {
		carModelCode = aCarModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName to set
	 */
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the carEquipmentLineName
	 */
	public String getCarEquipmentLineName() {
		return carEquipmentLineName;
	}

	/**
	 * @param aCarEquipmentLineName the carEquipmentLineName to set
	 */
	public void setCarEquipmentLineName(String aCarEquipmentLineName) {
		carEquipmentLineName = aCarEquipmentLineName;
	}

	/**
	 * @return the carGearboxName
	 */
	public String getCarGearboxName() {
		return carGearboxName;
	}

	/**
	 * @param aCarGearboxName the carGearboxName to set
	 */
	public void setCarGearboxName(String aCarGearboxName) {
		carGearboxName = aCarGearboxName;
	}

	/**
	 * @return the carEngineName
	 */
	public String getCarEngineName() {
		return carEngineName;
	}

	/**
	 * @param aCarEngineName the carEngineName to set
	 */
	public void setCarEngineName(String aCarEngineName) {
		carEngineName = aCarEngineName;
	}

	/**
	 * @return the orderDate
	 */
	public Date getOrderDate() {
		return orderDate;
	}

	/**
	 * @param aOrderDate the orderDate to set
	 */
	public void setOrderDate(Date aOrderDate) {
		orderDate = aOrderDate;
	}

	/**
	 * @return the upe
	 */
	public BigDecimal getUpe() {
		return upe;
	}

	/**
	 * @param aUpe the upe to set
	 */
	public void setUpe(BigDecimal aUpe) {
		upe = aUpe;
	}

}
