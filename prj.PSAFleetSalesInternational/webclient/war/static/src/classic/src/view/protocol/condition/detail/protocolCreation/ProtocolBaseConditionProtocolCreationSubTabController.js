/**
 * Protocol Base Condition Protocol Creation Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 23.06.2023
 */
Ext.define('PSAFS.view.protocol.condition.detail.protocolCreation.ProtocolBaseConditionProtocolCreationSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionProtocolCreationSubTabController',

	requires: [
		'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel'
	],


	uses: [
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.ResourceUtils',
		'BC.utils.TaskUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel',
		'PSAFS.view.protocol.condition.massOperation.listDialog.ProtocolMassOperationListDialog',
		'PSAFS.view.protocol.condition.massOperation.problem.ProtocolMassOperationProblemDialog'
	],

	onRefresh: function () {
		this.getViewModel().getStore('gridStore').reload();
	},

	onGridStoreResponseData: function (store, data) {

		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassCreationDataImportTemplateGenerationPermissionLevel.name,
			d.protocolMassCreationDataImportTemplateGenerationPermissionLevel
		);
		vm.set('protocolMassOperationId',
			d.protocolMassOperationId
		);
		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassCreationDataImportPermissionLevel.name,
			d.protocolMassCreationDataImportPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationRejectionPermissionLevel.name,
			d.protocolMassOperationRejectionPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationListViewingPermissionLevel.name,
			d.protocolMassOperationListViewingPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.protocolMassOperationExecutionPermissionLevel.name,
			d.protocolMassOperationExecutionPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.changeTimestamp.name,
			d.changeTimestamp
		);

		vm.set(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorBrowseViewOTOModel.metadata.processInfo.name,
			d.processInfo);

		// if (d.processInfo) {
		// 	BC.utils.MessageUtils.showInfo("Process is running [" + d.processInfo.processType.text + "]. In process [" + d.processInfo.inProcessDescriptorCount + "] from [" + d.processInfo.totalDescriptorCount + "] ");
		// }
	},


	/**
	 *
	 * @param {String} value - CustomerName or National ID
	 * @param metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel} record
	 */
	customerRenderer: function (value, metadata, record) {
		if (record.get(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata.customerId.name)) {
			return BC.utils.LinkUtils.generateLink(
				value,
				function () {
					PSAFS.MainTabPanel.openCustomerDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata.customerId.name));
				},
				value);
		} else {
			return value;
		}
	},

	/**
	 *
	 * @param {String} value - CustomerName or National ID
	 * @param metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel} record
	 */
	customerCellRenderer: function (value, metadata, record) {
		return BC.utils.LinkUtils.generateLink(
			value,
			function () {
				PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata.protocolId.name));
			},
			value);
	},

	/**
	 *
	 * @param {String} value - CustomerName or National ID
	 * @param metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel} record
	 */
	protocolCellRenderer: function (value, metadata, record) {
		if (record.get(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata.protocolId.name)) {
			return BC.utils.LinkUtils.generateLink(
				value,
				function () {
					PSAFS.MainTabPanel.openProtocolDetailTab(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata.protocolId.name));
				},
				value);
		} else {
			return value;
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onImportTemplate: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			params = { protocolBaseConditionId: vm.get('protocolBaseConditionId') };

		BC.utils.ResourceUtils.generateAndDownloadFile({
			tContext: vm.get('tContext'),
			requestConfig: {
				url: 'massOperation/protocolMassCreationDataImportTemplate.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			}
		}, true);
	},

	/**
	 *
	 * @param {PSAFS.view.protocol.condition.massOperation.import.ProtocolMassOperationImportDialog} component
	 * @param {String} documentId
	 */
	onImportDialogSave: function (component, documentId) {
		const me = this,
			vm = this.getViewModel(),
			params = {
				protocolBaseConditionId: vm.get('protocolBaseConditionId'),
				documentId: documentId
			};

		BC.utils.TaskUtils.runAsyncTaskProcess({
			processTitle: PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.IMPORT_OF_PROTOCOLS_PROGRESS,
			requestConfig: {
				url: 'massOperation/importProtocolMassCreationDataAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			},
			finishCallbackFn: function (result, success) {
				if (success) {
					me.onRefresh();
				}
			}
		});


		// BC.utils.RequestUtils
		// 	.ajax({
		// 		url: 'massOperation/importProtocolMassCreationDataAsyncProcess.json',
		// 		params: BC.utils.RequestUtils.encodeRequestParams(params)
		// 	})
		// 	.then(function (result) {
		// 			if (result.success) {
		// 				me.onRefresh();
		// 			}
		// 		}
		// 	)
		// 	.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onImport: function (component, e) {
		this.getView().add(this.getView().importDialog).show();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onExecution: function (component, e) {
		const me = this;

		BC.Msg.confirm(
			PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_TITLE,
			Ext.String.format(PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_MSG, '--NAME--'),
			function (button) {
				if (button === 'yes') {
					me.doExecution();
				}
			});
	},

	/**
	 * @param {boolean} [forceExecution]
	 */
	doExecution: function (forceExecution = false) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		//v.setLoading(true);

		const params = {
			protocolMassOperationId: vm.get('protocolMassOperationId'),
			changeTimestamp: vm.get('changeTimestamp'),
			forceExecution: forceExecution
		};

//AsyncProcess
		BC.utils.TaskUtils.runAsyncTaskProcess({
			processTitle: PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.IMPORT_OF_PROTOCOLS_PROGRESS1,
			requestConfig: {
				url: 'massOperation/executeProtocolMassOperationAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			},
			/* we have to force different message box (then BC.msg), otherwise the messages in finishCallbackFn will be automatically closed...  */
			renderTo: Ext.getBody(),
			//renderTo: v.getEl(),
			finishCallbackFn: function (result, success) {
				/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationExecutionResultOTO} data */
				const data = result.data;
				if (data) {
					if (data.success) {
						me.onRefresh();
					} else {
						if (data.forceExecutionPossible) {
							BC.Msg.confirm(
								PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_TITLE,
								PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_FORCE_MSG,
								function (button) {
									if (button === 'yes') {
										me.doExecution(true);
									}
								});
						} else if (data.message) {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType.id
								});
						}
					}
				}
			}
		});

		// BC.utils.RequestUtils
		// 	.ajax({
		// 		url: 'massOperation/executeProtocolMassOperation.json',
		// 		params: BC.utils.RequestUtils.encodeRequestParams(params)
		// 	})
		// 	.then(function (result) {
		// 			/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationExecutionResultOTO} data */
		// 			const data = result.data;
		// 			if (result.success && data) {
		// 				if (data.success) {
		// 					me.onRefresh();
		// 				} else {
		// 					if (data.forceExecutionPossible) {
		// 						BC.Msg.confirm(
		// 							PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_TITLE,
		// 							PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.execution.CONFIRMATION_FORCE_MSG,
		// 							function (button) {
		// 								if (button === 'yes') {
		// 									me.doExecution(true);
		// 								}
		// 							});
		// 					}
		// 				}
		// 			}
		// 		}
		// 	)
		// 	.always(view.setLoading.bind(view, false))
		// 	.done();

	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onListViewing: function (component, e) {
		this.getView().add({ xtype: 'psafsProtocolMassOperationListDialog' }).show();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onRejection: function (component, e) {
		const me = this;


		BC.Msg.confirm(
			PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.rejection.CONFIRMATION_TITLE,
			PSAFS.i18n.text.view.protocol.condition.massOperation.ProtocolMassOperationBrowseTabController.rejection.CONFIRMATION_MSG,
			function (button) {
				if (button === 'yes') {
					const vm = me.getViewModel(),
						v = me.getView(),
						params = {
							protocolMassOperationId: vm.get('protocolMassOperationId'),
							changeTimestamp: vm.get('changeTimestamp')
						};
					v.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'massOperation/rejectProtocolMassOperation.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
								if (result.success) {
									me.onRefresh();
								}
							}
						)
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	/**
	 * @param {Ext.view.Table} component
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {Ext.data.Model} record
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onGridCellClick: function (component, td, cellIndex, record, tr, rowIndex, e) {
		const gridcolumn = component.ownerCt.getColumnManager().getHeaderAtIndex(cellIndex);
		const me = this;
		const m = PSAFS.modelGen.protocol.massoperation.ProtocolCreationDescriptorItemOTOModel.metadata;

		if (gridcolumn.dataIndex === m.message.name) {
			/** @type {boolean} value */
			const value = record.get(gridcolumn.dataIndex);

			if (value) {
				const dialog = this.getProtocolMassOperationProblemDialog();
				dialog.show();
				dialog.setProtocolDescriptorId(record.get(m.protocolOperationDescriptorId.name));
			}
		}
	},

	getProtocolMassOperationProblemDialog: function () {
		if (!this.__protocolMassOperationProblemDialog) {
			this.__protocolMassOperationProblemDialog = this.getView().add({
				xtype: 'psafsProtocolMassOperationProblemDialog',
				url: 'massOperation/protocolOperationMessageList.json'
			});
		}
		return this.__protocolMassOperationProblemDialog;
	}
});