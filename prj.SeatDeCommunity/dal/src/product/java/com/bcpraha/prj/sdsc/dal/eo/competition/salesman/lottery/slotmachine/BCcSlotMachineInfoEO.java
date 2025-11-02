package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachineInfoEO}
 * </p>
 * <p>
 * Description: Slot machine info EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:53
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SEQUENCE_NAME)
})
public class BCcSlotMachineInfoEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SLOT_MACHINE_INFO_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SLOT_MACHINE_INFO_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.SLOT_MACHINE_INFO_ID_NULLABLE, unique = true)
	private BCcDataId slotMachineInfoId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TOP_LINE_LENGTH)
	private String topLine;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_LABEL_LENGTH)
	private String currentPrizeLabel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.CURRENT_PRIZE_TEXT_LENGTH)
	private String currentPrizeText;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_LABEL_LENGTH)
	private String winningSlotMachineImageLabel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.WINNING_SM_IMAGE_ID_NULLABLE)
	private BCcImageEO winningSlotMachineImage;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.COINS_PER_ATTEMPT_LABEL_LENGTH)
	private String coinsPerAttemptLabel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_COINS_LABEL_LENGTH)
	private String availableCoinsLabel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.AVAILABLE_EXTRA_COINS_LABEL_LENGTH)
	private String availableExtraCoinsLabel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	private BCcSlotMachineButtonEO startButton;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.EXTRA_START_BUTTON_ID_NULLABLE)
	private BCcSlotMachineButtonEO extraStartButton;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.STOP_BUTTON_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.START_BUTTON_ID_NULLABLE)
	private BCcSlotMachineButtonEO stopButton;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.BACKGROUND_COLOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.BACKGROUND_COLOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.BACKGROUND_COLOR_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.BACKGROUND_COLOR_CODE_NULLABLE, length = BCcgMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.BACKGROUND_COLOR_CODE_LENGTH)
	private String backgroundColorCode;

	@Override
	protected Object getBusinessKey() {
		return getSlotMachineInfoId();
	}

	/**
	 * @return the identifier of the slot machine info
	 */
	public BCcDataId getSlotMachineInfoId() {
		return slotMachineInfoId;
	}

	/**
	 * Getter for property 'topLine'.
	 *
	 * @return Value for property 'topLine'.
	 */
	public String getTopLine() {
		return topLine;
	}

	/**
	 * Setter for property 'topLine'.
	 *
	 * @param aTopLine Value to set for property 'topLine'.
	 */
	public void setTopLine(String aTopLine) {
		topLine = aTopLine;
	}

	/**
	 * Getter for property 'title'.
	 *
	 * @return Value for property 'title'.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Setter for property 'title'.
	 *
	 * @param aTitle Value to set for property 'title'.
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	/**
	 * Getter for property 'description'.
	 *
	 * @return Value for property 'description'.
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Setter for property 'description'.
	 *
	 * @param aDescription Value to set for property 'description'.
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * Getter for property 'currentPrizeLabel'.
	 *
	 * @return Value for property 'currentPrizeLabel'.
	 */
	public String getCurrentPrizeLabel() {
		return currentPrizeLabel;
	}

	/**
	 * Setter for property 'currentPrizeLabel'.
	 *
	 * @param aCurrentPrizeLabel Value to set for property 'currentPrizeLabel'.
	 */
	public void setCurrentPrizeLabel(String aCurrentPrizeLabel) {
		currentPrizeLabel = aCurrentPrizeLabel;
	}

	/**
	 * Getter for property 'currentPrizeText'.
	 *
	 * @return Value for property 'currentPrizeText'.
	 */
	public String getCurrentPrizeText() {
		return currentPrizeText;
	}

	/**
	 * Setter for property 'currentPrizeText'.
	 *
	 * @param aCurrentPrizeText Value to set for property 'currentPrizeText'.
	 */
	public void setCurrentPrizeText(String aCurrentPrizeText) {
		currentPrizeText = aCurrentPrizeText;
	}

	/**
	 * Getter for property 'winningSlotMachineImageLabel'.
	 *
	 * @return Value for property 'winningSlotMachineImageLabel'.
	 */
	public String getWinningSlotMachineImageLabel() {
		return winningSlotMachineImageLabel;
	}

	/**
	 * Setter for property 'winningSlotMachineImageLabel'.
	 *
	 * @param aWinningSlotMachineImageLabel Value to set for property 'winningSlotMachineImageLabel'.
	 */
	public void setWinningSlotMachineImageLabel(String aWinningSlotMachineImageLabel) {
		winningSlotMachineImageLabel = aWinningSlotMachineImageLabel;
	}

	/**
	 * Getter for property 'winningSlotMachineImage'.
	 *
	 * @return Value for property 'winningSlotMachineImage'.
	 */
	public BCcImageEO getWinningSlotMachineImage() {
		return winningSlotMachineImage;
	}

	/**
	 * Setter for property 'winningSlotMachineImage'.
	 *
	 * @param aWinningSlotMachineImage Value to set for property 'winningSlotMachineImage'.
	 */
	public void setWinningSlotMachineImage(BCcImageEO aWinningSlotMachineImage) {
		winningSlotMachineImage = aWinningSlotMachineImage;
	}

	/**
	 * Getter for property 'coinsPerAttemptLabel'.
	 *
	 * @return Value for property 'coinsPerAttemptLabel'.
	 */
	public String getCoinsPerAttemptLabel() {
		return coinsPerAttemptLabel;
	}

	/**
	 * Setter for property 'coinsPerAttemptLabel'.
	 *
	 * @param aCoinsPerAttemptLabel Value to set for property 'coinsPerAttemptLabel'.
	 */
	public void setCoinsPerAttemptLabel(String aCoinsPerAttemptLabel) {
		coinsPerAttemptLabel = aCoinsPerAttemptLabel;
	}

	/**
	 * Getter for property 'availableCoinsLabel'.
	 *
	 * @return Value for property 'availableCoinsLabel'.
	 */
	public String getAvailableCoinsLabel() {
		return availableCoinsLabel;
	}

	/**
	 * Setter for property 'availableCoinsLabel'.
	 *
	 * @param aAvailableCoinsLabel Value to set for property 'availableCoinsLabel'.
	 */
	public void setAvailableCoinsLabel(String aAvailableCoinsLabel) {
		availableCoinsLabel = aAvailableCoinsLabel;
	}

	/**
	 * Getter for property 'availableExtraCoinsLabel'.
	 *
	 * @return Value for property 'availableExtraCoinsLabel'.
	 */
	public String getAvailableExtraCoinsLabel() {
		return availableExtraCoinsLabel;
	}

	/**
	 * Setter for property 'availableExtraCoinsLabel'.
	 *
	 * @param aAvailableExtraCoinsLabel Value to set for property 'availableExtraCoinsLabel'.
	 */
	public void setAvailableExtraCoinsLabel(String aAvailableExtraCoinsLabel) {
		availableExtraCoinsLabel = aAvailableExtraCoinsLabel;
	}

	/**
	 * Getter for property 'startButton'.
	 *
	 * @return Value for property 'startButton'.
	 */
	public BCcSlotMachineButtonEO getStartButton() {
		return startButton;
	}

	/**
	 * Setter for property 'startButton'.
	 *
	 * @param aStartButton Value to set for property 'startButton'.
	 */
	public void setStartButton(BCcSlotMachineButtonEO aStartButton) {
		startButton = aStartButton;
	}

	/**
	 * Getter for property 'extraStartButton'.
	 *
	 * @return Value for property 'extraStartButton'.
	 */
	public BCcSlotMachineButtonEO getExtraStartButton() {
		return extraStartButton;
	}

	/**
	 * Setter for property 'extraStartButton'.
	 *
	 * @param aExtraStartButton Value to set for property 'extraStartButton'.
	 */
	public void setExtraStartButton(BCcSlotMachineButtonEO aExtraStartButton) {
		extraStartButton = aExtraStartButton;
	}

	/**
	 * Getter for property 'stopButton'.
	 *
	 * @return Value for property 'stopButton'.
	 */
	public BCcSlotMachineButtonEO getStopButton() {
		return stopButton;
	}

	/**
	 * Setter for property 'stopButton'.
	 *
	 * @param aStopButton Value to set for property 'stopButton'.
	 */
	public void setStopButton(BCcSlotMachineButtonEO aStopButton) {
		stopButton = aStopButton;
	}

	/**
	 * Getter for property 'backgroundColorCode'.
	 *
	 * @return Value for property 'backgroundColorCode'.
	 */
	public String getBackgroundColorCode() {
		return backgroundColorCode;
	}

	/**
	 * Setter for property 'backgroundColorCode'.
	 *
	 * @param aBackgroundColorCode Value to set for property 'backgroundColorCode'.
	 */
	public void setBackgroundColorCode(String aBackgroundColorCode) {
		backgroundColorCode = aBackgroundColorCode;
	}
}
