package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDealerBusinessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcSalesAreaTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAreaEO}
 * </p>
 * <p>
 * Description: Sales area EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesAreaEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_SALES_AREA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE, unique = true)
	private BCcDataId salesAreaId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_NULLABLE, length = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_CODE_LENGTH)
	private String salesAreaCode;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_NULLABLE, length = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_NAME_LENGTH)
	private String salesAreaName;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_TYPE_NULLABLE)
	@Type(type = BCcSalesAreaTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.SALES_AREA_TYPE_NULLABLE)
	private BCnSalesAreaType salesAreaType;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.BUSINESS_TYPE_NULLABLE)
	@Type(type = BCcDealerBusinessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.BUSINESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.BUSINESS_TYPE_NULLABLE)
	private BCnDealerBusinessType businessType;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.REGION_ID_NULLABLE)
	private BCcRegionEO region;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	@OneToMany(mappedBy = BCcgEntityMetadata.SALES_AREA_RELATION_EO.SLAVE_SALES_AREA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSalesAreaRelationEO> masterSalesAreaRelationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.SALES_AREA_RELATION_EO.MASTER_SALES_AREA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSalesAreaRelationEO> slaveSalesAreaRelationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_SALES_AREA_EO.SALES_AREA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalSalesAreaEO> externalSalesAreaCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSalesAreaEO}
	 */
	public BCcSalesAreaEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSalesAreaId();
	}

	/**
	 * @return the salesAreaId
	 */
	public BCcDataId getSalesAreaId() {
		return salesAreaId;
	}

	@Override
	public BCcDataId getItemId() {
		return getSalesAreaId();
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the salesAreaCode
	 */
	public String getSalesAreaCode() {
		return salesAreaCode;
	}

	@Override
	public String getItemCode() {
		return getSalesAreaCode();
	}

	/**
	 * @param aSalesAreaCode the salesAreaCode to set
	 */
	public void setSalesAreaCode(String aSalesAreaCode) {
		salesAreaCode = aSalesAreaCode;
	}

	/**
	 * @return the salesAreaName
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	@Override
	public String getItemName() {
		return getSalesAreaName();
	}

	/**
	 * @param aSalesAreaName the salesAreaName to set
	 */
	public void setSalesAreaName(String aSalesAreaName) {
		salesAreaName = aSalesAreaName;
	}

	/**
	 * @return the salesAreaType
	 */
	public BCnSalesAreaType getSalesAreaType() {
		return salesAreaType;
	}

	/**
	 * @param aSalesAreaType the salesAreaType
	 */
	public void setSalesAreaType(BCnSalesAreaType aSalesAreaType) {
		salesAreaType = aSalesAreaType;
	}

	/**
	 * @return the businessType
	 */
	public BCnDealerBusinessType getBusinessType() {
		return businessType;
	}

	/**
	 * @param aBusinessType the businessType
	 */
	public void setBusinessType(BCnDealerBusinessType aBusinessType) {
		businessType = aBusinessType;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @param aRegion the region to set
	 */
	public void setRegion(BCcRegionEO aRegion) {
		region = aRegion;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the responsibleUser
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}

	/**
	 * @return the identifier of the responsible user
	 */
	public BCcDataId getResponsibleUserId() {
		if (responsibleUser == null) {
			return null;
		}
		return responsibleUser.getUserId();
	}

	/**
	 * @param aResponsibleUser the responsibleUser
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}

	/**
	 * @return the masterSalesAreaRelationCollection
	 */
	public Collection<BCcSalesAreaRelationEO> getMasterSalesAreaRelationCollection() {
		return masterSalesAreaRelationCollection;
	}

	/**
	 * @return the slaveSalesAreaRelationCollection
	 */
	public Collection<BCcSalesAreaRelationEO> getSlaveSalesAreaRelationCollection() {
		return slaveSalesAreaRelationCollection;
	}

	/**
	 * @return the externalSalesAreaCollection
	 */
	public Collection<BCcExternalSalesAreaEO> getExternalSalesAreaCollection() {
		return externalSalesAreaCollection;
	}
}
