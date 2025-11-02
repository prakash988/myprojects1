/**
 * Mass Operation Detail Tab Controller
 *
 * @author ilja.meleskevic
 * @since 06/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.MassOperationDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsMassOperationDetailTabController',

	requires: [
		'BC.component.Button',
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.TextField',
		'BC.component.multiselector.MultiSelectorField',
		'BC.i18n',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.TaskUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationITOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolValidityUpdateDataOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel',
		'PSAFS.view.protocol.condition.massOperation.problem.ProtocolMassOperationProblemDialog',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog',
		'PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialog',
		'PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog',
		'PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog',
		'PSAFS.view.protocol.massOperation.carModelRulesDialog.MassOperationCarModelRulesDialog',
		'PSAFS.view.protocol.massOperation.detail.dialog.descriptorCarModelGrid.DescriptorCarModelGridDialog',
		'PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialog',
		'PSAFS.view.protocol.massOperation.detail.dialog.updateProcessDialog.MassModificationExecuteUpdateProcessDialog'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.DateUtils'
	],

	onRefresh: function () {
		this.getViewModel().set('processInfo', null);
		this.onRender();
		this.getViewModel().getStore('gridStore').reload();
	},

	onClose: function () {
		if (this.getViewModel().get('transactionId')) {
			this.rollbackProtocolModificationDescriptorTransaction();
		}
		this.getView().destroy();
	},

	rollbackProtocolModificationDescriptorTransaction: function () {
		const v = this.getView(),
			vm = this.getViewModel();
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/rollbackProtocolModificationDescriptorTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId'),
					transactionId: vm.get('transactionId')
				})
			})
			.then((result) => {
				if (result.success === true) {
					v.destroy();
				}
			}).done();
	},

	onRender: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/readProtocolMassModificationDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId')
				}),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				/** @type {PSAFS.protocol.massoperation.ProtocolMassModificationDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('protocolMassModificationDetailData', data);
					vm.set('processInfo', data.processInfo);
					vm.linkTo('actionPermissionsLink', '{actionPermissions}');

					vm.set('headerMode', BC.utils.RecordUtils.idOf(data.operationState) !== PSAFS.EnumMetadata.protocol.ProtocolMassOperationState.constants.EXECUTED.name || PSAFS.EnumMetadata.protocol.ProtocolMassOperationState.constants.CANCELLED.name
						? BC.utils.BehaviorUtils.modes.edit
						: BC.utils.BehaviorUtils.modes.view);

					if (vm.get('isFirstRender')) {
						me.processOperationType(BC.utils.RecordUtils.idOf(data.operationType));
						vm.set('isFirstRender', false);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {String} operationType
	 */
	processOperationType: function (operationType) {
		const headerContainer = this.getView().down('psafsHeaderContainer');

		switch (operationType) {
			case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_UPDATE.name:
				this.processProtocolUpdateData(headerContainer);
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_CREATION.name:
				this.processProtocolCreationData(headerContainer);
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.ADD_LEASERS.name:
				this.processAddLeasersData(headerContainer);
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.PROTOCOL_VALIDITY_UPDATE.name:
				this.processProtocolValidityUpdateData(headerContainer);
				break;
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel();
		const m = PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTOModel.metadata;

		/** @type {PSAFS.protocol.massoperation.ProtocolModificationDescriptorBrowseViewOTO} */
		const d = data.data;

		//set permission to enable bcTransactionSelectionGridPlugin functionality
		d.protocolModificationDescriptorSelectionModificationPermissionLevel = d.actionPermissions.protocolModificationDescriptorSelectionModificationPermissionLevel;

		vm.set(m.protocolModificationDescriptorListExportPermissionLevel.name, d.protocolModificationDescriptorListExportPermissionLevel);
		vm.set('isImportantFieldChanged', false);
		this.processSelectionPluginButtons();
		vm.set('actionPermissions', d.actionPermissions);
		vm.set('processInfo', d.processInfo);
	},
	/**
	 *
	 * @param {PSAFS.protocol.massoperation.ProtocolMassModificationActionPermissionsOTO} actionPermissions
	 */
	processActionPermissions: function (actionPermissions) {
		const vm = this.getViewModel(),
			isImportantFieldChanged = vm.get('isImportantFieldChanged');
		let updatedPermissions = {};
		for (const [permissionName, permissionValue] of Object.entries(actionPermissions)) {
			isImportantFieldChanged && BC.utils.BehaviorUtils.isEnabled(permissionValue)
				? updatedPermissions[permissionName] = BC.utils.BehaviorUtils.behaviors.DISABLED.name
				: updatedPermissions[permissionName] = permissionValue;
		}
		vm.set('actionPermissions', updatedPermissions);
		this.processSelectionPluginButtons();
	},

	processSelectionPluginButtons: function () {
		const isImportantFieldChanged = this.getViewModel().get('isImportantFieldChanged'),
			pluginButtons = this.getView().down('bcBrowseGridPanel').getPlugin('massOperationDetailTabSelectionGridPlugin').toolbarButtons;
		pluginButtons.forEach(btn => isImportantFieldChanged ? btn.disable() : btn.enable());
	},

	processAddLeasersData: function (headerContainer) {
		const addLeasersDataContainer = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 700,
			defaults: {
				labelWidth: 150,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly,
			},
			items: [
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROCESSNAME,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationName,
					required: true,
					allowBlank: false,
					maxWidth: 500,
				},
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.LEASERVALIDFROM,
					metadata: [PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData, PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.validSince],
					permissionLevel: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.validSinceFieldPermissionLevel
					],
					bind: {
						maxValue: '{protocolMassModificationDetailData.addLeasersData.maximalValidSince}',
						minValue: '{protocolMassModificationDetailData.addLeasersData.minimalValidSince}'
					},
					required: true,
					maxWidth: 300,
					listeners: {
						change: 'onChange'
					}
				},
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.LEASERVALIDTILL,
					metadata: [PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData, PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.validUntil],
					reference: 'leaseValidUntilField',
					permissionLevel: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.validUntilFieldPermissionLevel
					],
					bind: {
						maxValue: '{protocolMassModificationDetailData.addLeasersData.maximalValidUntil}',
						minValue: '{protocolMassModificationDetailData.addLeasersData.minimalValidUntil}'
					},
					maxWidth: 300,
					listeners: {
						change: 'onChange'
					}
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.MASSUPDATESTATUS,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationState,
					fieldStyle: 'font-weight: bold;'
				},
			]
		};
		const selectLeasersMultiselectorFieldContainer = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 400,
			defaults: {
				labelWidth: 150,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly,
			},
			items: [
				{
					xtype: 'fieldcontainer',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'bcMultiSelectorField',
							metadata: [PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData,
								PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.leaserList],
							permissionLevel: [
								PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.addLeasersData,
								PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationAddLeasersDataOTOModel.metadata.leaserListFieldPermissionLevel
							],
							multiSelector: {
								columns: {
									items: [
										{
											dataIndex: 'text',
											text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.multiSelector.column.leaserName.TEXT,
											width: 200
										},
										{
											dataIndex: 'customerCode',
											text: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.multiSelector.column.leaserId.TEXT,
											width: 200
										},
									]
								},
								selectToolConfig: BC.component.Button.createButtonChoose({
									formLine: true,
								}),
								search: {
									field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
									bind: {
										store: '{availableProtocolMassModificationLeaserListStore}'
									},
								},
								height: 150,
								maxHeight: 150
							},
							listeners: {
								change: 'onChange'
							}

						},
					]
				}
			]
		};

		headerContainer.insert(0, addLeasersDataContainer);
		headerContainer.insert(1, selectLeasersMultiselectorFieldContainer);

	},

	processProtocolValidityUpdateData: function (headerContainer) {
		const protocolValidityUpdateData = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 700,
			// margin: '0 10 0 0',
			defaults: {
				labelWidth: 150,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly,
			},
			items: [
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROCESSNAME,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationName,
					required: true,
					allowBlank: false,
					maxWidth: 500,
				},
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.PSAFS.view.protocol.massOperation.detail.MassOperationDetailTab.header.label.PROTOCOLVALIDITYUPDATEDATA,
					metadata: [PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolValidityUpdateData, PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolValidityUpdateDataOTOModel.metadata.validUntil],
					permissionLevel: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolValidityUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolValidityUpdateDataOTOModel.metadata.validUntilFieldPermissionLevel
					],
					bind: {
						maxValue: '{protocolMassModificationDetailData.protocolValidityUpdateData.maximalValidUntil}',
						minValue: '{protocolMassModificationDetailData.protocolValidityUpdateData.minimalValidUntil}'
					},
					required: true,
					allowBlank: false,
					maxWidth: 300,
					listeners: {
						change: 'onChange'
					}

				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.MASSUPDATESTATUS,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationState,
					fieldStyle: 'font-weight: bold;'
				},
			]
		};

		const infoBoxText = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 700,
			defaults: {
				labelWidth: 150
			},
			items: [
				{
					xtype: 'box',
					html: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.INFOBOXTEXT,
				}
			]
		}

		headerContainer.insert(0, protocolValidityUpdateData);
		headerContainer.insert(1, infoBoxText);

	},

	processProtocolUpdateData: function (headerContainer) {
		const protocolUpdateDataContainer1 = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 600,
			defaults: {
				labelWidth: 250,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly,
			},
			items: [
				{
					xtype: 'bcTextField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.OPERATIONNAME,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationName,
					required: true,
					allowBlank: false,
					maxWidth: 500,
				},
				{
					xtype: 'bcDateField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.REQUESTVALIDFROMDATE,
					permissionLevel: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.validSinceFieldPermissionLevel
					],
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.validSince
					],
					required: true,
					allowBlank: false,
					maxWidth: 400,
					bind: {
						maxValue: '{protocolMassModificationDetailData.protocolUpdateData.maximalValidSince}',
						minValue: '{protocolMassModificationDetailData.protocolUpdateData.minimalValidSince}'
					},
					listeners: {
						change: 'onChange'
					}
				},
				{
					xtype: 'bcDisplayField',
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.ORIGINALREQUESTVALIDFROMDATE,
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.originalValidSince
					],
					maxWidth: 350,
				}
			]
		};

		const protocolUpdateDataContainer2 = {
			xtype: 'container',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			width: 700,
			defaults: {
				labelWidth: 200,
				xtype: 'bcDisplayField',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.editableForEditOnly,
			},
			items: [
				{
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROTOCOLBASECONDITIONCODE,
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.protocolBaseConditionCode
					]
				},
				{
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROTOCOLBASECONDITIONNAME,
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.protocolBaseConditionName
					]
				},
				{
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROTOCOLTYPENAME,
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.protocolTypeName
					]
				},
				{
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.PROTOCOLBASECONDITIONSTATE,
					metadata: [
						PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.protocolUpdateData,
						PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationProtocolUpdateDataOTOModel.metadata.protocolBaseConditionState
					]
				},
				{
					fieldLabel: PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.header.label.MASSUPDATESTATUS,
					metadata: PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationDetailOTOModel.metadata.operationState,
					renderer: function (val) {
						const operationState = Ext.isObject(val) ? val.text : val;
						return '<strong>' + operationState + '</strong>'
					}
				},
			]
		};
		headerContainer.insert(0, protocolUpdateDataContainer1);
		headerContainer.insert(1, protocolUpdateDataContainer2);
	},

	processProtocolCreationData: function (headerContainer) {
		BC.utils.MessageUtils.showNotYetImplementedWarning();
	},


	handleProtocolMassModification: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			protocolMassModificationDetailData = vm.get('protocolMassModificationDetailData'),
			operationType = BC.utils.RecordUtils.idOf(protocolMassModificationDetailData.operationType);

		const params = BC.utils.RecordUtils.getByTOMetadata(protocolMassModificationDetailData, PSAFS.modelGen.protocol.massoperation.ProtocolMassOperationITOModel.metadata);

		if (operationType === PSAFS.EnumMetadata.protocol.ProtocolMassOperationType.constants.ADD_LEASERS.name) {
			const leaserIdList = [];
			protocolMassModificationDetailData.addLeasersData.leaserList.forEach((item) => {
				leaserIdList.push(BC.utils.RecordUtils.idOf(item))
			})

			params.addLeasersData = {
				leaserIdList: leaserIdList,
				validSince: protocolMassModificationDetailData.addLeasersData.validSince,
				validUntil: protocolMassModificationDetailData.addLeasersData.validUntil
			}

			if (params.addLeasersData.validSince && params.addLeasersData.validUntil) {
				const since = (Ext.isDate(params.addLeasersData.validSince))
					? params.addLeasersData.validSince
					: Ext.Date.parse(params.addLeasersData.validSince, BC.utils.DateUtils.formats.SERVER);
				const until = (Ext.isDate(params.addLeasersData.validUntil))
					? params.addLeasersData.validUntil
					: Ext.Date.parse(params.addLeasersData.validUntil, BC.utils.DateUtils.formats.SERVER);

				if (until < since) {
					const leaseValidUntilField = v.lookupReference('leaseValidUntilField'),
						errorMsg = PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.validUntil.ERROR_MSG;

					leaseValidUntilField.setActiveError(errorMsg);

					BC.utils.MessageUtils.showMsgBox(
						{
							msg: errorMsg,
							type: BC.EnumMetadata.messageType.constants.ERROR.name
						}, function () {
							leaseValidUntilField.focus();
						});
					return;

				}

			}
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/modifyProtocolMassModification.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then((result) => {

				/** @type {PSAFS.protocol.massoperation.ProtocolMassModificationModificationResultOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.getStore('gridStore').reload();
					vm.set('protocolMassModificationDetailData', data.detail);
					vm.set('processInfo', data.detail.processInfo);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onAddProtocolsBtn: function () {
		this.getView().add({
			xtype: 'psafsMassOperationAddProtocolDialog',
			listeners: {
				datachanged: 'onRefresh'
			},
		}).show();

	},

	doRemoveSelectedProtocols: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.utils.TaskUtils.runAsyncTaskProcess({
			requestConfig: {
				url: 'massOperation/deleteProtocolModificationDescriptorsAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId'),
					transactionId: vm.get('transactionId'),
				})
			},
			renderTo: v.getEl(),
			processTitle: BC.i18n.text.common.btn.remove.LABEL,
			statusInterval: 1000,
			refreshType: 'progress',
			finishCallbackFn: () => me.onRefresh()
		});
	},

	onRemoveSelectedBtn: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.view.protocol.massOperation.detail.MASSOPERATIONDETAILTABCONTROLLER,
			function (choice) {
				if (choice === 'yes') {
					me.doRemoveSelectedProtocols();
				}
			}
		);
	},

	onUpdateRulesBtn: function () {
		this.getView().add({
			xtype: 'psafsMassOperationCarModelRulesDialog',
			listeners: {
				datachanged: 'onRender'
			}
		}).show();
	},

	onInternalCommentBtn: function () {
		let v = this.getView(),
			dlg = v.add({
				xtype: 'psafsMassModificationInternalCommentDialog'
			});

		dlg.show();
	},

	onReady4ExecutionBtn: function () {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/markProtocolMassOperationAsReadyForExecution.json',
				params: {
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					changeTimestamp: vm.get('protocolMassModificationDetailData.changeTimestamp')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {PSAFS.common.ModificationResultOTO} data */
					const data = result.data;

					if (result.success && data) {
						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(data.message, (data.success) ? me.refreshWithBrowseGrid() : Ext.emptyFn);
						} else {
							if (data.success) {
								me.refreshWithBrowseGrid();
							}
						}
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onReopen4EditingBtn: function () {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/unmarkProtocolMassOperationAsReadyForExecution.json',
				params: {
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					changeTimestamp: vm.get('protocolMassModificationDetailData.changeTimestamp')
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {PSAFS.common.ModificationResultOTO} data */
					const data = result.data;
					if (result.success && data) {
						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(data.message, (data.success) ? me.refreshWithBrowseGrid() : Ext.emptyFn);
						} else {
							if (data.success) {
								me.refreshWithBrowseGrid();
							}
						}
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onExecuteUpdateProcess: function () {
		let v = this.getView(),
			me = this,
			dlg = v.add({
				xtype: 'psafsMassModificationExecuteUpdateProcessDialog'
			});
		dlg.on('dataChanged', me.refreshWithBrowseGrid, me);
		dlg.show();
	},

	refreshWithBrowseGrid: function () {
		let v = this.getView();
		v.fireEvent('datachanged');
		this.onRefresh();
	},

	onDeleteBtn: function () {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/deleteProtocolMassOperation.json',
				params: {
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					changeTimestamp: vm.get('protocolMassModificationDetailData.changeTimestamp')
				}
			})
			.then(function (result) {
					if (result.success) {
						v.fireEvent('datachanged');
						if (Ext.Element.getActiveElement()) {
							Ext.get(Ext.Element.getActiveElement()).blur()//removes focus, fixes error while destroying panel right after save
						}
						v.destroy();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancelSchedulingBtn: function () {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.cancelSchedule.dialog.TITLE,
			PSAFS.i18n.text.view.protocol.massOperation.detail.MassOperationDetailTabController.cancelSchedule.dialog.TEXT,
			function (choice) {
				if (choice === 'yes') {
					v.setLoading(true);

					BC.utils.RequestUtils
						.ajax({
							url: 'massOperation/cancelScheduledProtocolMassOperationExecution.json',
							params: {
								protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
								changeTimestamp: vm.get('protocolMassModificationDetailData.changeTimestamp')
							},
							tContext: vm.get('tContext')
						})
						.then(function (result) {
								/** @type {PSAFS.common.ModificationResultOTO} data */
								const data = result.data;
								if (result.success && data) {
									if (data.message) {
										BC.utils.MessageUtils.showMsgBox(data.message, (data.success) ? me.refreshWithBrowseGrid() : Ext.emptyFn);
									} else {
										if (data.success) {
											me.refreshWithBrowseGrid();
										}
									}
								}
							}
						).always(v.setLoading.bind(v, false))
						.done();
				}
			}
		);
	},

	onItemClick: function () {
		BC.utils.MessageUtils.showNotYetImplementedWarning();
	},

	/**
	 *
	 * @param {String} value
	 * @param {Object}  metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel} record
	 * @returns {string|null}
	 */
	protocolValidityChangeTypeRenderer: function (value, metadata, record) {
		const protocolValidityChangeType = BC.utils.RecordUtils.idOf(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata.protocolValidityChangeType.name));

		switch (protocolValidityChangeType) {
			case PSAFS.EnumMetadata.protocol.ProtocolValidityChangeType.constants.EXTENSION.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-protocolValidityChangeType-extension';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolValidityChangeType.constants.REDUCTION.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-protocolValidityChangeType-reduction';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolValidityChangeType.constants.NO_CHANGE.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-protocolValidityChangeType-noChange';
				break;
		}
		return value;
	},

	/**
	 *
	 * @param {String} value
	 * @param {Object}  metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel} record
	 * @returns {string|null}
	 */
	dataConsistencyStateRenderer: function (value, metadata, record) {
		const dataConsistencyState = BC.utils.RecordUtils.idOf(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata.dataConsistencyState.name));

		switch (dataConsistencyState) {
			case PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants.ERROR.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-dataConsistencyState-error';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants.INFO.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-dataConsistencyState-info';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants.OK.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-dataConsistencyState-ok';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants.UNKNOWN.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-dataConsistencyState-unknown';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationDataConsistencyState.constants.WARNING.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-dataConsistencyState-warning';
				break;
		}
		return value.text;
	},

	/**
	 *
	 * @param {String} value
	 * @param {Object}  metadata
	 * @param {PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel} record
	 * @returns {string|null}
	 */
	executionStateRenderer: function (value, metadata, record) {
		const executionState = BC.utils.RecordUtils.idOf(record.get(PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata.executionState.name));
		let text = value.text;
		switch (executionState) {
			case PSAFS.EnumMetadata.protocol.ProtocolOperationExecutionState.constants.ERROR.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-executionState-error';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationExecutionState.constants.IN_PROCESS.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-executionState-in-process';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationExecutionState.constants.DONE.name:
				metadata.tdCls += ' psafs-protocol-massoperation-detail-executionState-done';
				break;
			case PSAFS.EnumMetadata.protocol.ProtocolOperationExecutionState.constants.NONE.name:
				//metadata.tdCls += ' psafs-protocol-massoperation-detail-executionState-none';
				text = '';
				break;
		}
		return text;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	handleCarModelOverlappingList: function (component, e) {
		const record = component.$widgetRecord,
			/**
			 * @type {Boolean} isCarModelOverlapping
			 */
			isCarModelOverlapping = record.getData().isCarModelOverlapping,
			m = PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata;

		if (isCarModelOverlapping) {
			const dialog = this.getView().add({
				xtype: 'psafsDescriptorCarModelGridDialog',
				viewModel: {
					data: {
						protocolModificationDescriptorId: record.getData()[m.protocolModificationDescriptorId.name]
					}
				}
			});
			dialog.show();
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	handleStatusMessageList: function (component, e) {
		const record = component.$widgetRecord,
			/**
			 * @type {Boolean} isStatusMessage
			 */
			isStatusMessage = record.getData().message,
			m = PSAFS.modelGen.protocol.massoperation.ProtocolModificationDescriptorItemOTOModel.metadata;

		if (isStatusMessage) {
			const dialog = this.getProtocolMassOperationProblemDialog();
			dialog.show();
			dialog.setProtocolDescriptorId(record.get(m.protocolModificationDescriptorId.name));
		}
	},

	getProtocolMassOperationProblemDialog: function () {
		if (!this.__protocolMassOperationProblemDialog) {
			this.__protocolMassOperationProblemDialog = this.getView().add({
				xtype: 'psafsProtocolMassOperationProblemDialog',
				url: 'massOperation/readProtocolModificationDescriptorMessageList.json'
			});
		}
		return this.__protocolMassOperationProblemDialog;
	},

	/**
	 * @param {Ext.Component} component
	 */
	onBeforeClose: function (component) {
		if (this.getViewModel().get('transactionId')) {
			this.rollbackProtocolModificationDescriptorTransaction();
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel(),
			actionPermissions = vm.get('actionPermissions');

		if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
			if (this.getView().down('bcFormPanel').isValid()) {
				if (Ext.isEmpty(vm.get('processInfo').processType)) {
					vm.set('isImportantFieldChanged', true);
					me.processActionPermissions(actionPermissions);
				}


			} else {
				vm.set('isImportantFieldChanged', false)
			}
		}
	},

});