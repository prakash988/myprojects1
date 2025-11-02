package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelItemModificationCommand}
 * </p>
 * <p>
 * Description: Protocol car model item modification workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 4:45 PM
 */
public abstract class BCcProtocolCarModelItemModificationCommand<S, T extends BCiCellValueOTO<S>> extends
		BCcWorkflowStepCommand<BCiProtocolCarModelModificationWorkflowResult, BCiProtocolCarModelModificationWorkflowResult> {

	/**
	 * @param aProtocolCarModelItemOTO protocol car model item OTO
	 * @return cell
	 */
	public abstract T getCell(BCiProtocolCarModelItemOTO aProtocolCarModelItemOTO);

	/**
	 * @param aCellValueOTO cell value
	 * @return new value
	 */
	public abstract S provideNewValue(T aCellValueOTO);

	/**
	 * @param aProtocolCarModelId protocol car model id
	 * @param aTransactionId transaction id
	 * @param aNewValue new value
	 * @param aChangeTimestamp change time stamp
	 * @param aFilter filter
	 * @return BCiProtocolCarModelModificationResultOTO
	 */
	public abstract BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelItem(
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, S aNewValue, Long aChangeTimestamp, BCigdDataFilterITO<?> aFilter);

	@Override
	public BCiProtocolCarModelModificationWorkflowResult execute(BCiProtocolCarModelModificationWorkflowResult aProtocolCarModelModificationWorkflowResult) {

		BCcDataId transactionId = aProtocolCarModelModificationWorkflowResult.getTransactionId();
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = aProtocolCarModelModificationWorkflowResult.getProtocolCarModelModificationResultOTO();

		BCiProtocolCarModelItemOTO currentProtocolCarModelItem = protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem();

		T cellValueOTO = getCell(currentProtocolCarModelItem);

		S newValue = provideNewValue(cellValueOTO);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiProtocolCarModelModificationResultOTO newProtocolCarModelModificationResultOTO = modifyProtocolCarModelItem(
				currentProtocolCarModelItem.getProtocolCarModelId(),
				transactionId,
				newValue,
				cellValueOTO.getChangeTimestamp(),
				emptyFilter);

		return new BCcProtocolCarModelModificationWorkflowResult(newProtocolCarModelModificationResultOTO, transactionId);
	}
}
