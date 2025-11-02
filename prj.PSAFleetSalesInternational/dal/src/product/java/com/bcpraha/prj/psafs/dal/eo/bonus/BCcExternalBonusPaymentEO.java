package com.bcpraha.prj.psafs.dal.eo.bonus;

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
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalBonusPaymentEO}
 * </p>
 * <p>
 * Description: The bonus payment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.3.2022 0:11
 */
@Entity
@Table(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalBonusPaymentEO extends BCcCommonPersistentEO implements
		BCiExternalSystemExportableDataEO<BCcExternalBonusPaymentLogEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_BONUS_PAYMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_BONUS_PAYMENT_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_BONUS_PAYMENT_ID_NULLABLE, unique = true)
	private BCcDataId externalBonusPaymentId;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.BONUS_PAYMENT_ID_NULLABLE)
	private BCcBonusPaymentEO bonusPayment;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_IDENT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_IDENT_NULLABLE, length = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_IDENT_LENGTH)
	private String externalDataIdent;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.EXTERNAL_DATA_CHANGED_AT_NULLABLE)
	private Date externalDataChangedAt;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	@Column(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.IS_EXPORT_REQUIRED_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.IS_EXPORT_REQUIRED_NULLABLE)
	private boolean isExportRequired;

	@Nullable(BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.EBO_EXTERNAL_BONUS_PAYMENT_ENTITY.LAST_EXTERNAL_EXPORT_LOG_ID_NULLABLE)
	private BCcExternalBonusPaymentLogEO lastExternalExportLog;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_BONUS_PAYMENT_LOG_EO.EXTERNAL_BONUS_PAYMENT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalBonusPaymentLogEO> externalLogCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getExternalBonusPaymentId();
	}

	/**
	 * Gets external bonus payment id.
	 *
	 * @return the external bonus payment id
	 */
	public BCcDataId getExternalBonusPaymentId() {
		return externalBonusPaymentId;
	}

	/**
	 * Gets external system.
	 *
	 * @return the external system
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * Sets external system.
	 *
	 * @param aExternalSystem the external system
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * Gets bonus payment.
	 *
	 * @return the bonus payment
	 */
	public BCcBonusPaymentEO getBonusPayment() {
		return bonusPayment;
	}

	/**
	 * Sets bonus payment.
	 *
	 * @param aBonusPayment the bonus payment
	 */
	public void setBonusPayment(BCcBonusPaymentEO aBonusPayment) {
		bonusPayment = aBonusPayment;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets external data ident.
	 *
	 * @return the external data ident
	 */
	public String getExternalDataIdent() {
		return externalDataIdent;
	}

	/**
	 * Sets external data ident.
	 *
	 * @param aExternalDataIdent the external data ident
	 */
	public void setExternalDataIdent(String aExternalDataIdent) {
		externalDataIdent = aExternalDataIdent;
	}

	/**
	 * Gets external data changed at.
	 *
	 * @return the external data changed at
	 */
	public Date getExternalDataChangedAt() {
		return externalDataChangedAt;
	}

	/**
	 * Sets external data changed at.
	 *
	 * @param aExternalDataChangedAt the external data changed at
	 */
	public void setExternalDataChangedAt(Date aExternalDataChangedAt) {
		externalDataChangedAt = aExternalDataChangedAt;
	}

	/**
	 * Is export required boolean.
	 *
	 * @return the boolean
	 */
	@Override
	public boolean isExportRequired() {
		return isExportRequired;
	}

	/**
	 * Sets export required.
	 *
	 * @param aExportRequired the export required
	 */
	@Override
	public void setExportRequired(boolean aExportRequired) {
		isExportRequired = aExportRequired;
	}

	/**
	 * Gets last external export log.
	 *
	 * @return the last external export log
	 */
	@Override
	public BCcExternalBonusPaymentLogEO getLastExternalExportLog() {
		return lastExternalExportLog;
	}

	/**
	 * Sets last external export log.
	 *
	 * @param aLastExternalExportLog the last external export log
	 */
	@Override
	public void setLastExternalExportLog(BCcExternalBonusPaymentLogEO aLastExternalExportLog) {
		lastExternalExportLog = aLastExternalExportLog;
	}

	/**
	 * Gets external log collection.
	 *
	 * @return the external log collection
	 */
	@Override
	public Collection<BCcExternalBonusPaymentLogEO> getExternalLogCollection() {
		return externalLogCollection;
	}
}
