package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCentralAccountEO}
 * </p>
 * <p>
 * Description: Central account EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 14:31
 */
@Entity
@Table(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.SEQUENCE_NAME)
})
public class BCcCentralAccountEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE, unique = true)
	private BCcDataId centralAccountId;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.RRDI_NUMBER_NULLABLE)
	private String rrdiNumber;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.WEBDAC_NUMBER_NULLABLE)
	private String webdacNumber;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACCOUNT_NAME_NULLABLE)
	private String accountName;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACTOR_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACTOR_TYPE_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACTOR_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ACTOR_TYPE_NULLABLE)
	private String actorType;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.CITY_NULLABLE)
	private String city;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_ENTITY.ZIP_NULLABLE)
	private String zip;

	@OneToMany(mappedBy = BCcgEntityMetadata.CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_EO.CENTRAL_ACCOUNT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCentralAccountProtocolSalesTypeEO> centralAccountProtocolSalesTypeCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getCentralAccountId();
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @return the centralAccountId
	 */
	public BCcDataId getCentralAccountId() {
		return centralAccountId;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @param aRrdiNumber the rrdiNumber
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
	}

	/**
	 * @return the webdacNumber
	 */
	public String getWebdacNumber() {
		return webdacNumber;
	}

	/**
	 * @param aWebdacNumber the webdacNumber
	 */
	public void setWebdacNumber(String aWebdacNumber) {
		webdacNumber = aWebdacNumber;
	}

	/**
	 * @return the accountName
	 */
	public String getAccountName() {
		return accountName;
	}

	/**
	 * @param aAccountName the accountName
	 */
	public void setAccountName(String aAccountName) {
		accountName = aAccountName;
	}

	/**
	 * @return the actorType
	 */
	public String getActorType() {
		return actorType;
	}

	/**
	 * @param aActorType the actorType
	 */
	public void setActorType(String aActorType) {
		actorType = aActorType;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the centralAccountProtocolSalesTypeCollection
	 */
	public Collection<BCcCentralAccountProtocolSalesTypeEO> getCentralAccountProtocolSalesTypeCollection() {
		return centralAccountProtocolSalesTypeCollection;
	}
}
