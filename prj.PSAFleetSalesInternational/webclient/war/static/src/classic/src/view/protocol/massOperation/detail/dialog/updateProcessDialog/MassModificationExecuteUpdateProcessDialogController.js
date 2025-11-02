/**
 * Mass Modification Execute Update Process Dialog Controller
 *
 * @author bretislav.kindl
 * @since 19.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMassModificationExecuteUpdateProcessDialogController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationExecutionITOModel',
		'PSAFS.utils.SkippableMessageListUtils'
	],

	onRefresh: function () {
		const vm = this.getViewModel(),
			v = this.getView(),
			radioExecutionModeGroup = v.lookupReference('radioExecutionModeGroup');
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/readProtocolMassOperationExecutionData.json',
				params: {
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					tContext: vm.get('tContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.protocol.massoperation.ProtocolMassOperationExecutionDataOTO} data
					 */
					let data = result.data;
					vm.set('executeDialogData', data);
					let radioItems = [];
					data.availableExecutionModeList.forEach((item) => {
						let newRadioItem = {
							inputValue: item.id,
							boxLabel: item.text
						};
						if (data.executionMode.id === item.id) {
							newRadioItem.checked = true;
							vm.set('radioExecutionModeValue', item.id);
						}
						radioItems.push(newRadioItem);
					});
					radioExecutionModeGroup.removeAll();
					radioExecutionModeGroup.add(radioItems);
				}
			}).always(function () {
			v.setLoading(false);
		}).done();
	},

	onClose: function () {
		this.getView().destroy();
	},

	onExecuteUpdate: function () {
		const vm = this.getViewModel(),
			me = this,
			v = this.getView();

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('executeDialogData'), PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationExecutionITOModel.metadata);
		params.executionMode = vm.get('radioExecutionModeValue');

		/**
		 *
		 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedMessageCodeList
		 */
		const saveFn = function (confirmedMessageCodeList = null) {
			params['confirmedMessageCodeList'] = confirmedMessageCodeList;
			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'massOperation/executeProtocolMassOperationDialog.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					if (result.success) {

						/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationExecutionResultOTO} */
						const data = result.data;

						if (!data.success) {
							if (Ext.isEmpty(data.skippableMessageList) || !Ext.isEmpty(data.message)) {
								BC.utils.MessageUtils.showMsgBox({
									msg: data.message.text,
									type: data.message.messageType
								});
							}
							PSAFS.utils.SkippableMessageListUtils.processModificationResult(data, vm.get('tContext'), saveFn);
						} else {
							const refreshCallback = () => {
								v.fireEvent('dataChanged');
								me.onClose();
							};
							refreshCallback();
						}
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		};
		saveFn();
	}
});