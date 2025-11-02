package com.bcpraha.prj.sdsc.dal.eo.sale;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalUnassignedGsCarEO}
 * </p>
 * <p>
 * Description: The external unassigned DeSy car EO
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
 * @date 29.2.2016 13:36:58
 */

@Entity
@Table(name = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalUnassignedGsCarEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.UNASSIGNED_DESY_CAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.UNASSIGNED_DESY_CAR_ID_FIELD_NAME, nullable = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.UNASSIGNED_DESY_CAR_ID_NULLABLE, unique = true)
	private BCcDataId unassignedGsCarId;

	@Nullable(BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.COMMISSION_NUMBER_NULLABLE, length = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.COMMISSION_NUMBER_LENGTH)
	private String commissionNumber;

	@Nullable(BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.COMMISSION_YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_REGISTRATION_ENTITY.COMMISSION_YEAR_NULLABLE)
	private Integer commissionYear;

	@Nullable(BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SALESMAN_ID_NULLABLE)
	@ManyToOne(optional = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SALESMAN_ID_NULLABLE, fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.ESC_UNASSIGNED_DESY_CAR_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	/**
	 * Constructs {@link BCcExternalUnassignedGsCarEO}
	 */
	public BCcExternalUnassignedGsCarEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUnassignedGsCarId();
	}

	/**
	 * @return the unassignedGsCarId
	 */
	public BCcDataId getUnassignedGsCarId() {
		return unassignedGsCarId;
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @param aCommissionNumber the commissionNumber to set
	 */
	public void setCommissionNumber(String aCommissionNumber) {
		commissionNumber = aCommissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * @param aCommissionYear the commissionYear to set
	 */
	public void setCommissionYear(Integer aCommissionYear) {
		commissionYear = aCommissionYear;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}
}
