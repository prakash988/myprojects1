// /**
//  * Protocol Mass Operation BrowseTab Controller
//  *
//  * @author ilja.meleskevic
//  * @since 18/04/2024
//  */
// Ext.define('PSAFS.component.grid.protocol.massOperation.ProtocolMassOperationGridController', {
// 	extend: 'Ext.app.ViewController',
// 	alias: 'controller.psafsProtocolMassOperationGridController',
//
// 	requires: [
// 		'BC.utils.BehaviorUtils',
// 		'BC.utils.DateUtils',
// 		'BC.utils.LinkUtils',
// 		'BC.utils.MessageUtils',
// 		'BC.utils.RecordUtils',
// 		'PSAFS.component.Button',
// 		'PSAFS.component.grid.massUpdate.dialog.MassUpdateCreateDialog',
// 		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel',
// 		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel',
// 		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel',
// 		'PSAFS.view.protocol.massOperation.detail.MassOperationDetailTab'
// 	],
//
// 	/* Browse Grid */
//
// 	onRefresh: function () {
// 		this.getViewModel().getStore('gridStore').reload();
// 	},
//
// 	/**
// 	 * @param {BC.data.GridStore} store
// 	 * @param {Object} data  {
// 	 */
// 	onGridStoreResponseData: function (store, data) {
// 		const vm = this.getViewModel(),
// 			/** @type {PSAFS.protocol.massoperation.ProtocolMassOperationBrowseViewOTO} */
// 			d = data.data;
//
// 		vm.set(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel.metadata.protocolMassOperationListExportPermissionLevel.name, d.protocolMassOperationListExportPermissionLevel);
//
// 		vm.set(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationBrowseViewOTOModel.metadata.protocolMassModificationCreationPermissionLevel.name, d.protocolMassModificationCreationPermissionLevel);
// 	},
//
// 	/**
// 	 *
// 	 * @param {String} value
// 	 * @param {Object}  metadata
// 	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel} record
// 	 * @returns {string|*|null}
// 	 */
// 	baseConditionNameRenderer: function (value, metadata, record) {
// 		const operationGroup = BC.utils.RecordUtils.idOf(record.data.operationGroupType),
// 			operationType = BC.utils.RecordUtils.idOf(record.data.operationType),
// 			protocolBaseConditionId = record.get(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata.protocolBaseConditionId.name);
//
// 		if (!operationGroup) {
// 			return null;
// 		}
//
// 		let tabMode = BC.utils.BehaviorUtils.modes.view,
// 			activeTab = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolBaseConditionBaseDataPermissionLevel.name,
// 			callback = function () {
// 				PSAFS.MainTabPanel.openProtocolBaseCondition(protocolBaseConditionId, tabMode, activeTab);
// 			};
//
// 		if (operationGroup === PSAFS.EnumMetadata.protocol.ProtocolMassOperationGroupType.constants.PROTOCOL_BASE_CONDITION.name) {
// 			switch (operationType) {
// 				case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_CREATION.name:
// 					activeTab = PSAFS.modelGen.protocol.condition.ProtocolBaseConditionDetailOTOModel.metadata.viewProtocolCreationDescriptorListPermissionLevel.name;
// 					break;
// 				case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_UPDATE.name:
// 					callback = function () {
// 						BC.utils.MessageUtils.showNotYetImplementedWarning();
// 					}
// 					break;
// 			}
//
// 		} else if (operationGroup === PSAFS.EnumMetadata.protocol.ProtocolMassOperationGroupType.constants.GLOBAL.name) {
// 			switch (operationType) {
// 				case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.ADD_LEASERS.name:
// 					callback = function () {
// 						BC.utils.MessageUtils.showNotYetImplementedWarning();
// 					}
// 					break;
// 				case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_VALIDITY_UPDATE.name:
// 					callback = function () {
// 						BC.utils.MessageUtils.showNotYetImplementedWarning();
// 					}
// 					break;
// 			}
// 		}
// 		return BC.utils.LinkUtils.generateLink(value, callback, value, true);
// 	},
//
// 	/**
// 	 *
// 	 * @param {String} value
// 	 * @param {Object}  metadata
// 	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel} record
// 	 * @returns {string|null}
// 	 */
// 	protocolWithErrorsRenderer: function (value, metadata, record) {
// 		metadata.tdCls -= ' psafs-protocol-massoperation-protocolWithErrorsCount';
// 		if (value && record.get(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata.protocolWithErrorsCount.name)) {
// 			metadata.tdCls += ' psafs-protocol-massoperation-protocolWithErrorsCount';
// 			return value;
// 		}
// 		return '';
// 	},
//
// 	/**
// 	 *
// 	 * @param {String} value
// 	 * @param {Object}  metadata
// 	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel} record
// 	 * @returns {string|null}
// 	 */
// 	protocolWithWarningsRenderer: function (value, metadata, record) {
// 		metadata.tdCls -= ' psafs-protocol-massoperation-protocolWithWarningsCount';
// 		if (value && record.get(PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel.metadata.protocolWithWarningsCount.name)) {
// 			metadata.tdCls += ' psafs-protocol-massoperation-protocolWithWarningsCount';
// 			return value;
// 		}
// 		return '';
// 	},
//
// 	/**
// 	 *
// 	 * @param {String} value
// 	 * @param {Object}  metadata
// 	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel} record
// 	 * @returns {string|null}
// 	 */
// 	executedAtRenderer: function (value, metadata, record) {
// 		const operationState = BC.utils.RecordUtils.idOf(record.data.operationState);
//
// 		return operationState === PSAFS.EnumMetadata.protocol.ProtocolMassOperationState.constants.EXECUTED.name
// 			? BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY)
// 			: '';
// 	},
//
// 	/**
// 	 *
// 	 * @param {String} value
// 	 * @param {Object}  metadata
// 	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationItemOTOModel} record
// 	 * @returns {string|null}
// 	 */
// 	executedByRenderer: function (value, metadata, record) {
// 		const operationState = BC.utils.RecordUtils.idOf(record.data.operationState);
//
// 		return operationState === PSAFS.EnumMetadata.protocol.ProtocolMassOperationState.constants.EXECUTED.name
// 			? value
// 			: '';
// 	},
//
// 	/**
// 	 * @param {Ext.Component} cmp
// 	 */
// 	onGridRender: function (cmp) {
// 		let tt = cmp.getDockedItems('toolbar[dock="top"]');
// 		let menuItems = ['-',
// 			/* HPTASK ilja.meleskevic 30/04/2024 15:10  add proper permission for this btn!  */
// 			PSAFS.component.Button.createButtonSplit({
// 				text: PSAFS.i18n.text.component.grid.massUpdate.MassUpdateGridController.button.CREATEMASSUPDATE,
// 				iconCls: 'fa fa-code-branch',
// 				listeners: {
// 					click: 'onCreateMassUpdateProcess'
// 				},
// 				bind: {
// 					permissionLevel: '{protocolMassModificationCreationPermissionLevel}'
// 				},
// 				highlight: true
// 			}),
// 		];
// 		if (tt.length > 0) {
// 			// Insert last before the `fill`...
// 			// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
// 			var i = tt[0].items.findIndexBy(function (item) {
// 				return item.isFill;
// 			});
// 			tt[0].insert(i, menuItems);
// 		}
// 	},
//
// 	/**
// 	 * @param {Ext.button.Button} component
// 	 * @param {Event} e
// 	 */
// 	onItemDetail: function (component, e) {
// 		// BC.utils.MessageUtils.showNotYetImplementedWarning()
// 		const me = this,
// 			vm = me.getViewModel(),
// 			selectedRecord = vm.get('selectedRecord').getData(),
// 			protocolMassOperationId = selectedRecord.protocolMassOperationId;
//
// 		PSAFS.MainTabPanel.openTab({
// 				xtype: 'psafsMassOperationDetailTab',
// 				viewModel: {
// 					data: {
// 						protocolMassOperationId: protocolMassOperationId
// 					}
// 				}
// 			},
// 		)
// 	},
//
// 	/* Dialog */
//
// 	/**
// 	 * @param {Ext.button.Button} component
// 	 * @param {Event} e
// 	 */
// 	onCreateMassUpdateProcess: function (component, e) {
// 		const me = this,
// 			v = me.getView(),
// 			vm = me.getViewModel(),
// 			protocolBaseConditionId = vm.get('protocolBaseConditionId');
//
// 		const params = {
// 			protocolBaseConditionId: protocolBaseConditionId,
// 		};
//
// 		v.setLoading(true);
//
// 		BC.utils.RequestUtils
// 			.ajax({
// 				url: 'massOperation/readProtocolMassModificationCreationData.json',
// 				tContext: vm.get('tContext'),
// 				params: BC.utils.RequestUtils.encodeRequestParams(params)
// 			})
// 			.then((result) => {
// 				/** @type{PSAFS.protocol.massoperation.ProtocolMassModificationCreationDataOTO} */
// 				const data = result.data;
//
// 				if (result.success === true && data) {
// 					me.onProtocolMassModificationStoreResponseData(data);
// 					vm.set('protocolMassModificationCreationData', data);
//
// 					if (data.confirmationRequired) {
// 						me.processConfirmationDialog()
// 					} else {
// 						me.createProtocolMassModification({
// 							protocolBaseConditionId: data.protocolBaseConditionId,
// 							modificationType: BC.utils.RecordUtils.idOf(data.modificationType.modificationType)
// 						});
// 					}
// 				}
// 			}).always(v.setLoading.bind(v, false))
// 			.done();
// 	},
//
// 	/**
// 	 * @param {Object} data  {
// 	 */
// 	onProtocolMassModificationStoreResponseData: function (data) {
// 		const me = this,
// 			vm = me.getViewModel(),
// 			availableModificationTypeList = data.availableModificationTypeList;
//
// 		availableModificationTypeList.forEach((item, i) => {
// 			availableModificationTypeList[i].id = item.modificationType.id;
// 			availableModificationTypeList[i].text = item.modificationType.text;
// 		})
// 		vm.getStore('protocolMassModificationStore').loadRawData(availableModificationTypeList);
// 	},
//
// 	processConfirmationDialog: function () {
// 		const me = this,
// 			vm = me.getViewModel(),
// 			availableModificationTypeList = vm.get('protocolMassModificationCreationData').availableModificationTypeList,
// 			dlg = me.getView().add({ xtype: 'psafsMassUpdateCreateDialog' }),
// 			massUpdateDialogTextBefore = PSAFS.i18n.text.component.grid.massUpdate.MassUpdateGridController.processConfirmationDialog.MASSUPDATEDIALOGTEXTBEFORE,
// 			massUpdateDialogTextAfter = PSAFS.i18n.text.component.grid.massUpdate.MassUpdateGridController.processConfirmationDialog.MASSUPDATEDIALOGTEXTAFTER;
//
//
// 		let availableModificationTypes = '';
// 		availableModificationTypeList.forEach((item) => {
// 			availableModificationTypes = availableModificationTypes + '- ' + '<b>' + item.text + '</b> ' + item.description + '<br>';
// 		})
//
// 		vm.set('massUpdateDialogText', massUpdateDialogTextBefore + '<br>' + availableModificationTypes + massUpdateDialogTextAfter)
// 		dlg.show();
// 	},
//
// 	createProtocolMassModification: function (params) {
// 		const me = this,
// 			v = me.getView(),
// 			vm = me.getViewModel();
//
// 		v.setLoading(true);
//
// 		BC.utils.RequestUtils
// 			.ajax({
// 				url: 'massOperation/createProtocolMassModification.json',
// 				tContext: vm.get('tContext'),
// 				params: BC.utils.RequestUtils.encodeRequestParams(params)
// 			})
// 			.then((result) => {
// 				const data = result.data;
// 				if (result.success === true && data) {
// 					BC.utils.MessageUtils.showNotYetImplementedWarning();
// 				}
// 			}).always(v.setLoading.bind(v, false))
// 			.done();
// 	},
//
// 	/**
// 	 * @param {Ext.button.Button} component
// 	 * @param {Event} e
// 	 */
// 	onNext: function (component, e) {
// 		const me = this,
// 			vm = me.getViewModel(),
// 			v = me.getView(),
// 			dialog = v.down('psafsMassUpdateCreateDialog'),
// 			selectedMassUpdateActionType = vm.get('selectedMassUpdateActionType'),
// 			params = {
// 				protocolBaseConditionId: null,
// 				modificationType: BC.utils.RecordUtils.idOf(selectedMassUpdateActionType)
// 			};
// 		me.createProtocolMassModification(params);
// 		dialog.close();
// 	},
//
// });