/**
 * Protocol State Modification Dialog Controller
 *
 * @author simon.kohout
 * @since 22.02.2022
 */
Ext.define('PSAFS.view.protocol.detail.stateDialog.ProtocolStateModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolStateModificationDialogController',

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.ProtocolStateModificationDataITOModel',
		'PSAFS.modelGen.protocol.base.ProtocolStateOTOModel',
		'PSAFS.view.protocol.ProtocolOpportunityDialog'
	],

	onRefresh: function (protocolId) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			rgComboStore = vm.getStore('responsibleGroupStore');

		v.setLoading();

		const params = {
			protocolId: protocolId,
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/readProtocolStateModificationData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.ProtocolStateModificationDataOTO} data
				 */
				const data = result.data;
				if (result.success) {
					vm.set('protocolStateRecord', data);
					rgComboStore.loadRawData(data.availableResponsibleUserGroupList);
					let rgCombo = v.down('#responsibleGroupCombo');
					rgCombo.setAllowBlank(Ext.isEmpty(data.availableResponsibleUserGroupList));
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onProtocolStateModificationDialogOk: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			protocolStateRecord = vm.get('protocolStateRecord');

		v.setLoading(true);
		let params = BC.utils.RecordUtils.getByTOMetadata(protocolStateRecord, PSAFS.modelGen.protocol.ProtocolStateModificationDataITOModel.metadata),
			skippedProtocolBusinessRuleValidationList = vm.get('skippedProtocolBusinessRuleValidationList');

		if (!Ext.isEmpty(skippedProtocolBusinessRuleValidationList)) {
			params.skippedProtocolBusinessRuleValidationList = skippedProtocolBusinessRuleValidationList;
		}

		if (protocolStateRecord.opportunityData.opportunitySupported) {
			this.getOpportunityDialog().setOpportunityData(protocolStateRecord.opportunityData);
			this.getOpportunityDialog().setCallback(function (opportunityId) {
				params.opportunityId = opportunityId;
				this.lookupController().doSave(params, vm, v);
			})
			this.getOpportunityDialog().show();

		} else {
			params.opportunityId = null;
			this.doSave(params, vm, v);
		}


	},

	doSave: function (params, vm, v) {
		const me = this;

		BC.utils.RequestUtils
			.ajax({
				url: 'protocol/updateProtocolState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.protocol.ProtocolStateModificationResultOTO} */
					const data = result.data;
					if (data.success) {
						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType
								});
						}
						v.fireEvent('datachanged');
						v.destroy();
					} else {
						v.setLoading(false);
						// if data.success=false then data.businessRuleMessageList can not be empty
						if (data.message) {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType
								}, () => {
									me.businessRuleMessageListShow(data.businessRuleMessageList);
								});
						} else {
							me.businessRuleMessageListShow(data.businessRuleMessageList);
						}
					}
				} else {
					v.setLoading(false);
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @return {PSAFS.view.protocol.ProtocolOpportunityDialog}
	 */
	getOpportunityDialog: function () {
		if (!this.$opportunityDialog) {
			this.$opportunityDialog = this.getView().add({ xtype: 'psafsProtocolOpportunityDialog' });
		}
		return this.$opportunityDialog;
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
			me.onProtocolStateModificationDialogOk();
		} else {
			me.getViewModel().set('skippedProtocolBusinessRuleValidationList', []);
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} field
	 * @param {PSAFS.modelGen.protocol.base.ProtocolStateOTOModel} record
	 */
	onProtocolStateSelect: function (field, record) {
		if (field.hasFocus || (field.picker && field.picker.hasFocus)) {
			const vm = this.getViewModel(),
				dlg = field.up('psafsProtocolStateModificationDialog'),
				rgCombo = dlg.down('#responsibleGroupCombo'),
				rgComboStore = vm.getStore('responsibleGroupStore');

			rgComboStore.loadRawData(record.get(PSAFS.modelGen.protocol.base.ProtocolStateOTOModel.metadata.availableResponsibleUserGroupList.name), false);
			rgCombo.setValue(record.get(PSAFS.modelGen.protocol.base.ProtocolStateOTOModel.metadata.defaultResponsibleUserGroup.name));
			rgCombo.setAllowBlank(Ext.isEmpty(record.get(PSAFS.modelGen.protocol.base.ProtocolStateOTOModel.metadata.availableResponsibleUserGroupList.name)));
		}

	}
});