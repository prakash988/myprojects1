/**
 * Protocol Detail Sub Tab Controller
 *
 * @author priyanka.khatawate
 * @since 24-09-2020
 */
Ext.define('PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolDetailBaseDataSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.system.MandantKeyValueOTOModel'
	],

	uses: [
		'BC.utils.MessageUtils',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController',
		'PSAFS.modelGen.protocol.base.ChangedProtocolBaseDataITOModel',
		'PSAFS.modelGen.protocol.base.NewProtocolITOModel',
		'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel',
		'PSAFS.view.protocol.ProtocolOpportunityDialog'
	],

	/**
	 * @private
	 */
	refreshPending: false,

	/**
	 * @return {PSAFS.protocol.base.ProtocolBaseDataOTO | null}
	 */
	getProtocolBaseData: function () {
		return this.getViewModel().get('protocolBaseData');
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params,
			url;

		v.setLoading(true);

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create) {
			url = 'protocol/readProtocolBaseDataForNew.json';
			params = { customerId: vm.get('customerId') };
		} else {
			url = 'protocol/readProtocolBaseData.json';
			params = { protocolId: vm.get('protocolId') };
		}

		this.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					Ext.suspendLayouts();
					me.fixDateFields(data);
					vm.set('minimalValidSince', data.minimalValidSince);
					vm.set('maximalValidSince', data.maximalValidSince);
					me.getStore('promoCodeStore').loadRawData(data.promoCodeList);
					me.getStore('responsibleUserGroupStore').loadRawData(data.availableResponsibleUserGroupList);
					//me.getStore('benefitStore').loadRawData(data.protocolBenefitList);
					vm.set('protocolBaseData', data);
					vm.set('protocolRequestCreationPermissionLevel', data.protocolRequestCreationPermissionLevel);
					vm.set('protocolCancellationRequestCreationPermissionLevel', data.protocolCancellationRequestCreationPermissionLevel);
					Ext.resumeLayouts(true);
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},


	onEdit: function () {
		const vm = this.getViewModel();

		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
		this.loadPromoCodeStore(
			this.getStore('searchPromoCodeStore'),
			vm.get('protocolBaseData.validSince'),
			vm.get('protocolBaseData.protocolType.id')
		);

		/** @type{PSAFS.protocol.base.ProtocolBaseDataOTO} */
		const protocolBaseData = vm.get('protocolBaseData');

		if (BC.utils.BehaviorUtils.isEnabled(protocolBaseData.validUntilFieldPermissionLevel) && protocolBaseData.validSince < protocolBaseData.minimalValidSince) {
			vm.notify();
			this.getView().isValid();
		}

		// PSAFSI-3400 Protocol base data: implement forced validation if required
		if (vm.get('protocolBaseData.forceValidationRequired')) {
			this.validateProtocolAttributes();
		}
	},

	onNewProtocolRequestEvent: function (data) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		vm.set('protocolRequestCreationPermissionLevel', BC.EnumMetadata.permissionLevel.constants.DISABLED.name);
		if (v.hasListener('newprotocolrequest')) {
			v.fireEvent('newprotocolrequest', data);
		}
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		const vm = this.getViewModel();

		if ((vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create)) {
			vm.getParent().getView().destroy();
		} else {
			vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSave: function (component, e) {
		const me = this,
			v = me.getView();

		if (!v.isValid()) {
			return;
		}

		const vm = me.getViewModel(),
			isCreate = (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create),
			params = ((isCreate)
				? this.createNewProtocolITO()
				: this.createChangedProtocolBaseDataITO()),
			url = (isCreate)
				? 'protocol/createProtocol.json'
				: 'protocol/updateProtocolBaseData.json',
			skippedProtocolBusinessRuleValidationList = vm.get('skippedProtocolBusinessRuleValidationList');

		if (Ext.isEmpty(params.promoCodeList)) {
			// PDA: This is temporary solution - we plan to use the bcMultiSelectorField when the lib.Sencha.bc.common 7.2.5 will have been used
			BC.utils.MessageUtils.showWarning('At least one promo code must be selected.');
			return;
		}

		if (!Ext.isEmpty(skippedProtocolBusinessRuleValidationList)) {
			params.skippedProtocolBusinessRuleValidationList = skippedProtocolBusinessRuleValidationList;
		}


		if (this.getProtocolBaseData().opportunityData.opportunitySupported) {
			this.getOpportunityDialog().setCallback(function (opportunityId) {
				params.opportunityId = opportunityId;
				me.doSave(url, params, isCreate, vm, v);
			})
			this.getOpportunityDialog().show();

		} else {
			params.opportunityId = null;
			this.doSave(url, params, isCreate, vm, v);
		}
	},

	getOpportunityDialog: function () {
		if (!this.$opportunityDialog) {
			this.$opportunityDialog = this.getView().add({
				xtype: 'psafsProtocolOpportunityDialog',
				bind: {
					opportunityData: '{protocolBaseData.opportunityData}'
				}
			});
		}
		return this.$opportunityDialog;
	},

	/**
	 * @param {String} url
	 * @param {PSAFS.protocol.base.NewProtocolITO | PSAFS.protocol.base.ChangedProtocolBaseDataITO} params
	 * @param {Boolean} isCreate
	 * @param {PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabViewModel | Ext.app.ViewModel} vm
	 * @param {PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab | Ext.Component} v
	 */
	doSave: function (url, params, isCreate, vm, v) {
		const me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {

					if (isCreate) {
						/** @type {PSAFS.protocol.base.ProtocolCreationResultOTO} */
						const data = result.data;
						vm.getParent().set('protocolId', data.protocolId);
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
						me.onRefresh();
						v.fireEvent('datachanged', data);
					} else {
						/** @type {PSAFS.protocol.base.ProtocolModificationResultOTO} */
						const data = result.data;
						if (data.success) {
							vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
							me.onRefresh();
							if (data.messageList && data.messageList.length !== 0) {
								me.messageCycle(0, data.messageList, data.nextStep, () => v.fireEvent('datachanged', data));
							} else {
								v.fireEvent('datachanged', data);
							}
						} else {
							// if data.success=false then data.businessRuleMessageList can not be empty
							if (data.messageList && data.messageList.length !== 0) {
								me.messageCycle(0, data.messageList, "", function () {
									me.businessRuleMessageListShow(data.businessRuleMessageList);
								});
							} else {
								me.businessRuleMessageListShow(data.businessRuleMessageList);
							}
						}

					}
				} else {
					// const data = result.data;
					// if (data.messageList && data.messageList.length !== 0) {
					// 	me.messageCycle(0, data.messageList, "", null);
					// }else if(data.businessRuleMessageList && data.businessRuleMessageList.length > 0) {
					// 	me.businessRuleMessageListShow(data.businessRuleMessageList);
					// }
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.protocol.ProtocolBusinessRuleMessageOTO[]} businessRuleMessageList
	 * @param {number} businessRuleMessageListPosition
	 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedRuleTypeList
	 */
	businessRuleMessageListShow: function (businessRuleMessageList, businessRuleMessageListPosition = 0, confirmedRuleTypeList = []) {
		let me = this;
		if (businessRuleMessageList.length > businessRuleMessageListPosition) {
			let msg = businessRuleMessageList[businessRuleMessageListPosition];
			if (msg.skippable) {
				Ext.Msg.show({
					title: msg.messageType.text,
					message: msg.text,
					buttons: Ext.Msg.YESNO,
					icon: BC.Msg[msg.messageType.id],
					fn: function (btn) {
						if (btn === 'yes') {
							confirmedRuleTypeList.push(msg.ruleType);
							me.businessRuleMessageListShow(businessRuleMessageList, businessRuleMessageListPosition + 1, confirmedRuleTypeList);
						} else if (btn === 'no') {
							me.getViewModel().set('skippedProtocolBusinessRuleValidationList', []);
						}
					}
				});
			} else {
				BC.utils.MessageUtils.showMsgBox(
					{
						msg: msg.text,
						type: msg.messageType.id
					}, function () {
						me.businessRuleMessageListShow(businessRuleMessageList, businessRuleMessageListPosition + 1, confirmedRuleTypeList);
					});
			}
		} else if (businessRuleMessageListPosition > 0 && confirmedRuleTypeList.length === businessRuleMessageList.length) {
			me.getViewModel().set('skippedProtocolBusinessRuleValidationList', confirmedRuleTypeList);
			me.onModifyProtocolRequestState();
		} else {
			me.getViewModel().set('skippedProtocolBusinessRuleValidationList', []);
		}
	},

	/**
	 * Function for chaining msg callbacks
	 * @param {number}cycle
	 * @param {Object[]}list
	 * @param {string} nextStep
	 * @param {Function} callback
	 */
	messageCycle(cycle, list, nextStep, callback) {
		const me = this,
			v = me.getView();
		if (list.length >= (cycle + 2)) {
			return BC.utils.MessageUtils.showMsgBox(
				{
					msg: list[cycle].text,
					type: list[cycle].messageType
				}, () => {
					me.messageCycle(cycle + 1, list, nextStep, callback)
				});
		} else {
			return BC.utils.MessageUtils.showMsgBox(
				{
					msg: list[cycle].text,
					type: list[cycle].messageType
				}, () => {
					/* HPTASK simon.kohout 16.03.2021 16:26 the tab is currently open by the existence of transaction id - see onProtocolBaseDataChanged
					* we should be improve it so we can support more "next steps"
					*
					* */
					// if (nextStep === PSAFS.EnumMetadata.protocol.base.ProtocolModificationStep.constants.PROTOCOL_DISCOUNT_MODIFICATION.name) {
					// 	v.fireEvent('opendiscountdata');
					// }
					if (Ext.isFunction(callback)) {
						callback();
					}
				});
		}
	},

	/**
	 * @private
	 * @returns {PSAFS.protocol.base.NewProtocolITO}
	 */
	createNewProtocolITO: function () {
		const vm = this.getViewModel(),
			protocolBaseData = vm.get('protocolBaseData');

		/** @type {PSAFS.protocol.base.NewProtocolITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(protocolBaseData, PSAFS.modelGen.protocol.base.NewProtocolITOModel.metadata);
		r.promoCodeList = BC.utils.RecordUtils.idsOf(this.getStore('promoCodeStore').getRange());
		r.protocolBenefitList = PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController.benefitListForSubmit(r.protocolBenefitList);
		r.tcoCode = BC.utils.RecordUtils.idOf(r.tcoCode);
		r.cashCcbCode = BC.utils.RecordUtils.idOf(r.cashCcbCode);
		r.leaserCcbCode = BC.utils.RecordUtils.idOf(r.leaserCcbCode);

		return r;
	},

	/**
	 * @private
	 * @returns {PSAFS.protocol.base.ChangedProtocolBaseDataITO}
	 */
	createChangedProtocolBaseDataITO: function () {
		const vm = this.getViewModel(),
			protocolBaseData = vm.get('protocolBaseData');

		/** @type {PSAFS.protocol.base.ChangedProtocolBaseDataITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(protocolBaseData, PSAFS.modelGen.protocol.base.ChangedProtocolBaseDataITOModel.metadata);
		r.promoCodeList = BC.utils.RecordUtils.idsOf(this.getStore('promoCodeStore').getRange());
		r.protocolBenefitList = PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController.benefitListForSubmit(r.protocolBenefitList);
		r.tcoCode = BC.utils.RecordUtils.idOf(r.tcoCode);
		r.cashCcbCode = BC.utils.RecordUtils.idOf(r.cashCcbCode);
		r.leaserCcbCode = BC.utils.RecordUtils.idOf(r.leaserCcbCode);

		return r;
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {Ext.data.operation.Operation} operation
	 */
	onProtocolStateStoreBeforeLoad: function (store, operation) {
		operation.getProxy().extraParams['promoCodeList'] = BC.utils.RecordUtils.idsOf(this.getStore('promoCodeStore').getRange());
	},

	/**
	 * @private
	 * @param {PSAFS.protocol.base.ProtocolBaseDataOTO | PSAFS.protocol.base.ProtocolValidationResultOTO} data
	 */
	fixDateFields: function (data) {
		try {
			if (Ext.isString(data.validSince)) {
				data.validSince = Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.validUntil)) {
				data.validUntil = Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.minimalValidSince)) {
				data.minimalValidSince = Ext.Date.parse(data.minimalValidSince, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.maximalValidSince)) {
				data.maximalValidSince = Ext.Date.parse(data.maximalValidSince, BC.utils.DateUtils.formats.SERVER)
			}
		} catch (error) {
		}
	},


	/**
	 * @param {BC.component.form.DateField} validSinceDateField
	 */
	onValidSinceBlur: function (validSinceDateField) {
		const vm = this.getViewModel();
		let validUntil = vm.get('protocolBaseData.validUntil');

		if (validSinceDateField.isValid() && Ext.isEmpty(validUntil)) {
			// 31.12. of the same year as "validSince"
			validUntil = new Date(validSinceDateField.getValue().getFullYear(), 11, 31);
			vm.set('protocolBaseData.validUntil', validUntil);
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onMarketSelect: function (combo, record) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (!this.refreshPending && (combo.hasFocus || (combo.picker && combo.picker.hasFocus))) {
				vm.set('protocolBaseData.mandant', null);
				vm.set('protocolBaseData.protocolType', null);
				vm.set('protocolBaseData.promoCodeList', null);
				vm.set('protocolBaseData.protocolState', null);
				vm.set('protocolBaseData.responsibleUserGroup', null);
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {PSAFS.modelGen.system.MandantKeyValueOTOModel} newValue
	 */
	onMandantSelect: function (combo, newValue) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('protocolBaseData.protocolOwnerArea', null);
				vm.set('protocolBaseData.protocolType', null);
				vm.set('protocolBaseData.promoCodeList', null);
				vm.set('protocolBaseData.protocolState', null);
				vm.set('protocolBaseData.responsibleUserGroup', null);
				if (vm.getStore('protocolTypeStore')) {
					vm.getStore('protocolTypeStore').removeAll();
				}
			}
		}
		if (newValue) {
			vm.set('protocolBaseData.mandantCode', newValue.get(PSAFS.modelGen.system.MandantKeyValueOTOModel.metadata.mandantCode.name));
		}
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 */
	onValidSinceChange: function (field, newValue) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
				const vm = this.getViewModel();

				if (this.lookupReference('validSinceField').isValid() && this.lookupReference('protocolTypeField').getValue()) {
					vm.set('protocolBaseData.validSince', newValue);
					const tcoCodeStore = vm.getStore('tcoCodeStore');
					if (tcoCodeStore) {
						tcoCodeStore.reload();
					}
					this.loadPromoCodeStore(this.getStore('promoCodeStore'), newValue, vm.get('protocolBaseData.protocolType.id'), true);
					this.loadPromoCodeStore(this.getStore('searchPromoCodeStore'), newValue, vm.get('protocolBaseData.protocolType.id'));
					this.validateProtocolAttributes();
				}
			}
		}
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 * @param {Date} oldValue
	 */
	onValidUntilChange: function (field, newValue, oldValue) {
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
				if (this.lookupReference('validUntilField').isValid()) {
					this.getViewModel().set('protocolBaseData.validUntil', newValue);
					this.validateProtocolAttributes();
				}
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {PSAFS.modelGen.protocol.type.ProtocolTypeKeyValueOTOModel} record
	 */
	onProtocolTypeSelect: function (combo, record) {

		const v = this.getView(),
			vm = this.getViewModel();

		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {

				const tcoCodeStore = vm.getStore('tcoCodeStore');


				if (record === null) {
					vm.set('protocolBaseData.buybackType', null);
					vm.set('protocolBaseData.protocolLevel', null);
					vm.set('protocolBaseData.salesType', null);
					this.getStore('promoCodeStore').removeAll();
					if (tcoCodeStore) {
						tcoCodeStore.removeAll();
					}
				} else {
					vm.set('protocolBaseData.buybackType', record.get('protocolBuybackType'));
					vm.set('protocolBaseData.protocolLevel', record.get('protocolLevel'));
					vm.set('protocolBaseData.salesType', record.get('protocolSalesType'));
					this.loadPromoCodeStore(this.getStore('promoCodeStore'), vm.get('protocolBaseData.validSince'), record.getId(), true);
					this.loadPromoCodeStore(this.getStore('searchPromoCodeStore'), vm.get('protocolBaseData.validSince'), record.getId());
				}

				if (record != null && vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
					v.lookupReference('protocolState').clearValue();
					v.lookupReference('responsibleUserGroup').clearValue();
					if (vm.get('promoCodeStore')) {
						vm.get('promoCodeStore').removeAll();
					}
				}
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onPromoCodeChange: function (component, newValue, oldValue) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			this.validateProtocolAttributes();
		}
	},

	onProtocolOwnerSelect: function (field, record) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
				this.validateProtocolAttributes();
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} field
	 * @param {PSAFS.modelGen.protocol.base.ProtocolStateOTOModel} record
	 */
	onProtocolStateSelect: function (field, record) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {

				const v = this.getView(),
					vm = this.getViewModel(),
					rugStore = this.getStore('responsibleUserGroupStore'),
					rugm = PSAFS.modelGen.protocol.base.ProtocolStateOTOModel.metadata;


				if (record === null) {
					rugStore.removeAll();
				} else {
					rugStore.loadRawData(record.get(rugm.availableResponsibleUserGroupList.name));
				}

				if (record != null && vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
					const responsibleUserGroupField = v.lookupReference('responsibleUserGroup');
					if (record.get(rugm.defaultResponsibleUserGroup.name)) {
						responsibleUserGroupField.setValue(record.get(rugm.defaultResponsibleUserGroup.name));
					} else {
						responsibleUserGroupField.clearValue();
					}
					responsibleUserGroupField.setAllowBlank(Ext.isEmpty(record.get(rugm.availableResponsibleUserGroupList.name)));
				}

				this.validateProtocolAttributes();
			}
		}
	},

	onProtocolFinancingTypeSelect: function (field, record) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
				this.validateProtocolAttributes();
			}
		}
	},

	onCashCcbCodeChange: function (field, newValue) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
				this.getViewModel().set('protocolBaseData.cashCcbCode', newValue);
				this.validateProtocolAttributes();
			}
		}
	},

	onLeaserCcbCodeChange: function (field, newValue) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
				this.getViewModel().set('protocolBaseData.leaserCcbCode', newValue);
				this.validateProtocolAttributes();
			}
		}
	},

	/**
	 * @param {Ext.data.Store} store
	 * @param {Date} validSince
	 * @param {String} protocolTypeId
	 * @param {Boolean | null} [isDefault]
	 */
	loadPromoCodeStore: function (store, validSince, protocolTypeId, isDefault = false) {
		if (Ext.isEmpty(validSince) || Ext.isEmpty(protocolTypeId)) {
			return;
		}

		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				protocolId: vm.get('protocolBaseData.protocolId'),
				protocolTypeId: protocolTypeId,
				validSince: validSince,
				isDefault: isDefault,
				defaultPromoCodeIdList: isDefault ? BC.utils.RecordUtils.idsOf(store.getRange()) : null
			};

		v.setLoading(true);

		if (isDefault) {
			// we need to stop attribute validation - valid promo codes will be loaded from BL anyway
			store.removeAll();
		}

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readAvailablePromoCodeList.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success && result.data) {
					if (isDefault) {
						vm.set('protocolBaseData.promoCodeList', result.data);
						vm.notify();
						me.validateProtocolAttributes();
					} else {
						store.loadRawData(result.data);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	validateProtocolAttributes: function () {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel();

		vm.notify();
		if (!this.lookupReference('validSinceField').isValid() || !this.lookupReference('validUntilField').isValid()) {
			return;
		}


		const params = {
			customerId: vm.get('protocolBaseData.customerId'),
			mandantId: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.mandant')),
			protocolId: vm.get('protocolBaseData.protocolId'),
			protocolBaseConditionId: vm.get('protocolBaseData.protocolBaseConditionId'),
			validSince: vm.get('protocolBaseData.validSince'),
			validUntil: vm.get('protocolBaseData.validUntil'),
			protocolTypeId: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.protocolType')),
			promoCodeList: BC.utils.RecordUtils.idsOf(this.getStore('promoCodeStore').getRange()),
			protocolState: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.protocolState')),
			protocolOwnerAreaId: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.protocolOwnerArea')),
			protocolFinancingType: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.protocolFinancingType')),
			confidential: vm.get('protocolBaseData.confidential'),
			tcoCode: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.tcoCode')),
			cashCcbCode: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.cashCcbCode')),
			leaserCcbCode: BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.leaserCcbCode')),
			changeTimestamp: vm.get('protocolBaseData.changeTimestamp')
		};

		//check mandatory fields
		if (!params.customerId || !params.mandantId || !params.validSince || !params.validUntil || !params.protocolTypeId || Ext.isEmpty(params.promoCodeList)) {
			return;
		}

		v.setLoading(true);
		me.refreshPending = true;
		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readValidateProtocolAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.protocol.base.ProtocolValidationResultOTO} */
					const data = result.data;
					me.fixDateFields(data);
					vm.set('minimalValidSince', data.minimalValidSince);
					vm.set('maximalValidSince', data.maximalValidSince);

					if (data.protocolState && BC.utils.RecordUtils.idOf(vm.get('protocolBaseData.protocolState')) !== BC.utils.RecordUtils.idOf(data.protocolState.protocolState)) {
						vm.get('responsibleUserGroupStore').loadRawData(data.protocolState.availableResponsibleUserGroupList);
						v.lookupReference('responsibleUserGroup').setValue(data.protocolState.defaultResponsibleUserGroup);
						v.lookupReference('protocolState').setValue(data.protocolState.protocolState);
					}

					vm.set('protocolBaseData.protocolOwnerArea', data.protocolOwnerArea);
					vm.set('protocolBaseData.opportunityData', data.opportunityData);

					vm.set('protocolBaseData.cashCcbCodePermissionLevel', data.cashCcbCodePermissionLevel);
					vm.set('protocolBaseData.leaserCcbCodePermissionLevel', data.leaserCcbCodePermissionLevel);
					vm.set('protocolBaseData.tcoCodePermissionLevel', data.tcoCodePermissionLevel);

					vm.set('protocolBaseData.cashCcbCode', data.cashCcbCode);
					vm.set('protocolBaseData.leaserCcbCode', data.leaserCcbCode);
					vm.set('protocolBaseData.tcoCode', data.tcoCode);
					vm.set('protocolBaseData.protocolBaseConditionId', data.protocolBaseConditionId);
					vm.set('protocolBaseData.isConfidentialFlagPermissionLevel', data.isConfidentialFlagPermissionLevel);

					vm.notify();
					v.isValid();
					if (!result.data.success) {
						BC.utils.MessageUtils.showWarning(result.data.message);
					}
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},


	/**
	 * @param {Ext.form.field.Picker} field
	 */
	onResponsibleUserGroupExpand: function (field) {
		var r = 7;
	},

	onPromoCodeDataChange: function (el) {
		if (el.getData().length > 0) {
			this.getViewModel().set('promoCodeContainsData', true);
		} else {
			this.getViewModel().set('promoCodeContainsData', false);
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onConfidentialChange: function (component, newValue, oldValue) {
		if (this.getViewModel().get('subTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (component.hasFocus || (component.picker && component.picker.hasFocus)) {
				if (newValue) {
					BC.utils.MessageUtils.showWarning(
						PSAFS.i18n.text.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTabController.warningMessage.TEXT)
				}
				this.getViewModel().set('protocolBaseData.confidential', newValue);
				this.validateProtocolAttributes();
			}
		}

	}

});