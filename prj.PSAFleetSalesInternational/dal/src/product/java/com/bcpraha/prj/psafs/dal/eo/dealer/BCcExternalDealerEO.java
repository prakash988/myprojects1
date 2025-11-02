package com.bcpraha.prj.psafs.dal.eo.dealer;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemImportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDealerEO}
 * </p>
 * <p>
 * Description: External dealer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:03
 */
@Entity
@Table(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalDealerEO extends BCcCommonPersistentEO implements BCiExternalSystemImportableDataEO<BCcExternalDealerLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DEALER_ID_NULLABLE, unique = true)
	private BCcDataId externalDealerId;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_EXTERNAL_DEALER_ENTITY.LAST_EXTERNAL_IMPORT_LOG_ID_NULLABLE)
	private BCcExternalDealerLogEO lastExternalImportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_DEALER_LOG_EO.EXTERNAL_DEALER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalDealerLogEO> externalLogCollection = new ArrayList<>();

	/**
	 * Constructs {@link com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerEO}
	 */
	public BCcExternalDealerEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalDealerId();
	}

	/**
	 * @return the externalDealerId
	 */
	public BCcDataId getExternalDealerId() {
		return externalDealerId;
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
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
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
	 * @return the externalDataIdent
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * @param aExternalDataIdent the externalDataIdent
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * @return the externalDataChangedAt
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * @param aExternalDataChangedAt the externalDataChangedAt
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	/**
	 * @return the lastExternalImportLog
	 */
	public BCcExternalDealerLogEO getLastExternalImportLog() {
		return lastExternalImportLog;
	}

	/**
	 * @param aLastExternalImportLog the lastExternalImportLog
	 */
	public void setLastExternalImportLog(BCcExternalDealerLogEO aLastExternalImportLog) {
		lastExternalImportLog = aLastExternalImportLog;
	}

	/**
	 * @return the externalDealerLogCollection
	 */
	public Collection<BCcExternalDealerLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
