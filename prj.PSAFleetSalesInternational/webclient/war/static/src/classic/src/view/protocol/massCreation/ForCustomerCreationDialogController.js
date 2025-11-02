/**
 * ForCustomerCreationDialogController
 *
 * @author ilja.meleskevic
 * @since 18/09/2024
 */
Ext.define('PSAFS.view.protocol.massCreation.ForCustomerCreationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsForCustomerCreationDialogController',

	requires: [
		'BC.component.Button',
		'BC.component.form.ComboBox',
		'BC.component.multiselector.MultiSelectorField',
		'BC.model.KeyValueModel',
		'BC.modelGen.KeyValueOTOModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'Ext.form.FieldContainer',
		'Ext.layout.container.HBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataITOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerDefinitionDataITOModel',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerMandantItemITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (me.isCreate(vm))
				? 'massOperation/readProtocolMassCreationForCustomerCreationData.json'
				: 'massOperation/readProtocolMassCreationForCustomerDefinitionData.json',
			params = (me.isCreate(vm))
				? {
					customerId: vm.get('customerId')
				}
				: {
					protocolMassOperationId: vm.get('protocolMassOperationId')
				}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.set('protocolMassCreationForCustomerCreationData', data);
					me.processMandantList(data.mandantList);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	onSave: function () {
		const v = this.getView(),
			me = this,
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		let url, params;

		if (!v.getForm().isValid()) {
			return;
		}

		if (dialogMode === BC.utils.BehaviorUtils.modes.edit) {
			url = 'massOperation/modifyProtocolMassCreationForCustomerDefinition.json';
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolMassCreationForCustomerCreationData'), PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerDefinitionDataITOModel.metadata);
		}
		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
			url = 'massOperation/createProtocolMassCreationForCustomer.json';
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolMassCreationForCustomerCreationData'), PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataITOModel.metadata);
		}

		params.mandantList = this.processMandantListIto();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
							v.fireEvent('datachanged', result.data.id );
						} else {
							v.fireEvent('datachanged');
						}
					}
					me.onClose();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClose: function () {
		this.getView().destroy()
	},

	processMandantListIto: function () {
		const vm = this.getViewModel(),
			mandantList = [];

		vm.get('protocolMassCreationForCustomerCreationData.mandantList').forEach((mandant) => {
			if (Ext.isEmpty(mandant.protocolType)) return;
			mandantList.push(BC.utils.RecordUtils.getByTOMetadata(mandant, PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerMandantItemITOModel.metadata))
		})
		return mandantList;
	},

	createProtocolMassCreationForCustomerValidationParams: function () {
		const vm = this.getViewModel(),
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolMassCreationForCustomerCreationData'), PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerDefinitionDataITOModel.metadata),
			metadata = PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel.metadata;

		params.customerId = vm.get('customerId');
		params.protocolMassOperationId = vm.get('protocolMassOperationId');

		params.customerId = vm.get('protocolMassCreationForCustomerCreationData.' + metadata.customerId.name);
		params.mandantList = this.processMandantListIto();
		return params;
	},


	processSaveButtonBehavior: function () {
		const vm = this.getViewModel(),
			multiselectors = this.getView().query('bcMultiSelectorField');
		let promocodeListLength = 0;
		multiselectors.forEach((multiselectorField) => {
			const selectedMandant = vm.get('protocolMassCreationForCustomerCreationData.mandantList').find((mandantItem) => BC.utils.RecordUtils.idOf(mandantItem.mandant) === multiselectorField.reference);
			promocodeListLength += selectedMandant.promoCodeList.length
		})

		vm.set('saveButtonBehavior', promocodeListLength === 0 ? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED)
	},

	processMultiSelectors: function () {
		const vm = this.getViewModel(),
			multiselectors = this.getView().query('bcMultiSelectorField');

		multiselectors.forEach((multiselectorField) => {
			const selectedMandant = vm.get('protocolMassCreationForCustomerCreationData.mandantList').find((mandantItem) => BC.utils.RecordUtils.idOf(mandantItem.mandant) === multiselectorField.reference);
			multiselectorField.setValue(selectedMandant.promoCodeList)
			multiselectorField.setDisabled(Ext.isEmpty(selectedMandant.protocolType));
		})
		this.processSaveButtonBehavior()
	},

	validateProtocolMassCreationForCustomerDefinition: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.createProtocolMassCreationForCustomerValidationParams();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/validateProtocolMassCreationForCustomerDefinition.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.massoperation.ProtocolMassCreationForCustomerDefinitionValidationResultOTO} */
				const data = result.data;

				if (result.success === true && data) {
					const metadata = PSAFS.modelGen.protocol.massoperation.ProtocolMassCreationForCustomerCreationDataOTOModel.metadata;
					vm.set('protocolMassCreationForCustomerCreationData.' + metadata.validSince.name, data.validSince);
					vm.set('protocolMassCreationForCustomerCreationData.' + metadata.validUntil.name, data.validUntil);
					vm.set('protocolMassCreationForCustomerCreationData.' + metadata.mandantList.name, data.mandantList);

					vm.set('maximalValidSince', data.maximalValidSince);
					vm.set('minimalValidSince', data.minimalValidSince);

					me.processMultiSelectors()
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	/**
	 * @param {BC.field.Datefield} field
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onDateChange: function (field, newValue, oldValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode');

		if (field.hasFocus || (field.picker && field.picker.hasFocus) && dialogMode !== BC.utils.BehaviorUtils.modes.view) {
			vm.set('protocolMassCreationForCustomerCreationData.' + field.getMetadata().name, newValue);
			vm.notify();
			if (v.getForm().isValid()) {
				me.validateProtocolMassCreationForCustomerDefinition()
			}
		}
	},

	/**
	 *
	 * @param {String} mandantId
	 * @param {String} protocolTypeId
	 */
	onProtocolTypeSelected: function (mandantId, protocolTypeId) {
		const vm = this.getViewModel(),
			selectedMandant = vm.get('protocolMassCreationForCustomerCreationData.mandantList').find((item) => item.mandantId === mandantId);
		selectedMandant.protocolType = protocolTypeId;

		this.validateProtocolMassCreationForCustomerDefinition();
	},

	/**
	 *
	 * @param {Object|PSAFS.protocol.massoperation.ProtocolMassCreationForCustomerMandantItemOTO} item
	 */
	processMandantListItem: function (item) {
		const me = this,
			vm = this.getViewModel(),
			customerId = vm.get('customerId'),
			protocolMassOperationId = vm.get('protocolMassOperationId'),
			mandantId = item.mandantId,
			validSince = vm.get('protocolMassCreationForCustomerCreationData.validSince');

		return {
			xtype: 'fieldcontainer',
			margin: '20 0 0 0',
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'bcComboBox',
					fieldLabel: item.mandant.text,
					width: '55%',
					labelWidth: 100,
					editable: false,
					forceSelection: true,
					allowBlank: true,
					queryMode: 'remote',
					displayField: 'text',
					valueField: 'id',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForAll,
					bind: {
						behavior: '{selectProtocolTypeBehavior}'
					},
					store: {
						type: 'bcKeyValueStore',
						url: 'massOperation/readAvailableProtocolTypeList.json',
						tContext: '{tContext}',
						model: 'BC.model.KeyValueModel',
						addEmptyValue: false,
						proxy: {
							extraParams: {
								customerId: customerId,
								protocolMassOperationId: protocolMassOperationId,
								mandantId: mandantId,
								validSince: validSince
							}
						}
					},
					listeners: {
						/**
						 *
						 * @param {Ext.form.field.ComboBox} cmp
						 * @param {Ext.data.Model/Ext.data.Model[]} record
						 */
						select: function (cmp, record) {
							me.onProtocolTypeSelected(mandantId, BC.utils.RecordUtils.idOf(record))
						}
					}
				},
				{
					xtype: 'bcMultiSelectorField',
					reference: BC.utils.RecordUtils.idOf(item.mandant),
					flex: 1,
					required: true,
					allowBlank: false,
					margin: '5 0 0 20',
					multiSelector: {
						reloadSearchStoreOnPopupExpand: true,
						minHeight: 26,
						cls: 'pasfs-multi-selector',
						headerPosition: 'right',
						selectToolConfig: BC.component.Button.createButtonChoose({
							formLine: true
						}),
						search: {
							field: BC.modelGen.KeyValueOTOModel.metadata.text.name,
							listeners: {
								hide: function () {
									vm.set('saveButtonBehavior',
										Ext.isEmpty(this.up('bcMultiSelectorField').getValue())
											? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED)
								}
							},
							store: Ext.create('BC.store.KeyValueStore', {
								url: 'massOperation/readAvailablePromoCodeList.json',
								bind: {
									tContext: '{tContext}'
								},
								listeners: {
									/**
									 *
									 * @param {BC.store.KeyValueStore} store
									 * @param {Ext.data.operation.Operation} operation
									 * @param {Object} options
									 */
									beforeload: function (store, operation, options) {
										const selectedProtocol = vm.get('protocolMassCreationForCustomerCreationData.mandantList').find((mandant) => mandant.mandantId === item.mandantId),
											protocolTypeId = BC.utils.RecordUtils.idOf(selectedProtocol.protocolType);

										store.proxy.extraParams = {
											protocolTypeId: protocolTypeId,
											validSince: validSince
										}
									}
								}
							})
						},
					}
				}
			]
		}
	},

	/**
	 *
	 * @param {PSAFS.protocol.massoperation.ProtocolMassCreationForCustomerMandantItemOTO[]} mandantList
	 */
	processMandantList: function (mandantList) {
		const me = this,
			v = me.getView(),
			forCustomerCreationMandantListContainer = v.lookupReference('forCustomerCreationMandantListContainer'),
			mandantListItems = [];

		mandantList.forEach((listItem) => {
			mandantListItems.push(me.processMandantListItem(listItem))
		})

		forCustomerCreationMandantListContainer.add(mandantListItems);
		me.processMultiSelectors();
	}

});