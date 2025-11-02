package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.eo.car.BCcVehicleSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerVehicleSegmentEO}
 * </p>
 * <p>
 * Description: Customer vehicle segment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 159 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerVehicleSegmentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_VEHICLE_SEGMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_VEHICLE_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_VEHICLE_SEGMENT_ID_NULLABLE, unique = true)
	private BCcDataId customerVehicleSegmentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_NULLABLE)
	private BCcVehicleSegmentEO vehicleSegment;
	
	@Nullable(BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.TOTAL_VEHICLE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.TOTAL_VEHICLE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.TOTAL_VEHICLE_COUNT_NULLABLE)
	private Integer totalVehicleCount; 

	@Nullable(BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.MANDANT_VEHICLE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.MANDANT_VEHICLE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_VEHICLE_SEGMENT_ENTITY.MANDANT_VEHICLE_COUNT_NULLABLE)
	private Integer mandantVehicleCount; 
	
	/**
	 * Constructs {@link BCcCustomerVehicleSegmentEO}
	 */
	public BCcCustomerVehicleSegmentEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerVehicleSegmentId();
	}

	/**
	 * @return the customerVehicleSegmentId
	 */
	public BCcDataId getCustomerVehicleSegmentId() {
		return customerVehicleSegmentId;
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
	 * @return the vehicleSegment
	 */
	public BCcVehicleSegmentEO getVehicleSegment() {
		return vehicleSegment;
	}

	/**
	 * @return the identifier of the vehicle segment
	 */
	public BCcDataId getVehicleSegmentId() {
		if (vehicleSegment == null) {
			return null;
		}
		else {
			return vehicleSegment.getVehicleSegmentId();
		}
	}
	
	/**
	 * @param aVehicleSegment the vehicleSegment to set
	 */
	public void setVehicleSegment(BCcVehicleSegmentEO aVehicleSegment) {
		vehicleSegment = aVehicleSegment;
	}

	/**
	 * @return the totalVehicleCount
	 */
	public Integer getTotalVehicleCount() {
		return totalVehicleCount;
	}

	/**
	 * @param aTotalVehicleCount the totalVehicleCount to set
	 */
	public void setTotalVehicleCount(Integer aTotalVehicleCount) {
		totalVehicleCount = aTotalVehicleCount;
	}

	/**
	 * @return the mandantVehicleCount
	 */
	public Integer getMandantVehicleCount() {
		return mandantVehicleCount;
	}

	/**
	 * @param aMandantVehicleCount the mandantVehicleCount to set
	 */
	public void setMandantVehicleCount(Integer aMandantVehicleCount) {
		mandantVehicleCount = aMandantVehicleCount;
	}

}
