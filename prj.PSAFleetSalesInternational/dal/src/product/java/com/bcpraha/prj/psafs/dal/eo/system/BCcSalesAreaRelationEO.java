package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcSalesAreaTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAreaRelationEO}
 * </p>
 * <p>
 * Description: The sales area relation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 05.11.2021 10:05
 */
@Entity
@Table(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesAreaRelationEO extends BCcCommonPersistentEO  {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SALES_AREA_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SALES_AREA_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SALES_AREA_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId salesAreaRelationId;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO masterSalesArea;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_TYPE_NULLABLE)
	@Type(type = BCcSalesAreaTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.MASTER_SALES_AREA_TYPE_NULLABLE)
	private BCnSalesAreaType masterSalesAreaType;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SLAVE_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SLAVE_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SLAVE_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_RELATION_ENTITY.SLAVE_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO slaveSalesArea;
	
	/**
	 * Constructs {@link BCcSalesAreaRelationEO}
	 */
	public BCcSalesAreaRelationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSalesAreaRelationId();
	}

	/**
	 * @return the salesAreaRelationId
	 */
	public BCcDataId getSalesAreaRelationId() {
		return salesAreaRelationId;
	}

	/**
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getMasterSalesArea() {
		return masterSalesArea;
	}

	/**
	 * @param aSalesArea the salesArea to set
	 */
	public void setMasterSalesArea(BCcSalesAreaEO aSalesArea) {
		masterSalesArea = aSalesArea;
	}

	/**
	 * @return the masterSalesAreaType
	 */
	public BCnSalesAreaType getMasterSalesAreaType() {
		return masterSalesAreaType;
	}

	/**
	 * @param aMasterSalesAreaType the masterSalesAreaType
	 */
	public void setMasterSalesAreaType(BCnSalesAreaType aMasterSalesAreaType) {
		masterSalesAreaType = aMasterSalesAreaType;
	}

	/**
	 * @return the slaveSalesArea
	 */
	public BCcSalesAreaEO getSlaveSalesArea() {
		return slaveSalesArea;
	}

	/**
	 * @param aSlaveSalesArea the slaveSalesArea
	 */
	public void setSlaveSalesArea(BCcSalesAreaEO aSlaveSalesArea) {
		slaveSalesArea = aSlaveSalesArea;
	}
}
