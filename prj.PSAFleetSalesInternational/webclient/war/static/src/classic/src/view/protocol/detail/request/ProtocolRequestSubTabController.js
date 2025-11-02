/**
 * Protocol Request Sub Tab Controller
 *
 * @author priyanka.khatawate
 * @since 19-11-2020
 */
Ext.define('PSAFS.view.protocol.detail.request.ProtocolRequestSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolRequestSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.request.ProtocolRequestAssignmentITOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel',
		'PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialog'
	],

	uses: [
		'BC.utils.BehaviorUtils',
		'PSAFS.view.protocol.ProtocolOpportunityDialog'
	],

	onRefresh: function () {
		const vm = this.getViewModel(),
			me = this,
			view = me.getView(),
			params = {
				protocolRequestId: vm.get('protocolRequestId'),
				dataCorrection: vm.get('dataCorrection')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				/** @type {PSAFS.protocol.request.ProtocolRequestDataOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('dataCorrection', params.dataCorrection);
					if (data.protocolRequestType.id === PSAFS.EnumMetadata.protocol.ProtocolRequestType.constants.SOLICITATION.name) {
						vm.set('solicitationDependentFieldsHidden', false);
					}
					vm.set('protocolRequestData', data);
					vm.set('protocolRequestId', data.protocolRequestId);

					if (data.protocolRequestFinancingData.protocolFinancingTypeWarning) {
						vm.notify();
						view.lookupReference('protocolFinancingTypeCombo').markInvalid(PSAFS.i18n.text.view.protocol.detail.request.ProtocolRequestSubTabController.FINANCINGTYPEWARNING);
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onProtocolRequestChanged: function (protocolId, protocolRequestId, oldProtocolRequestId) {
		const me = this,
			v = me.getView();
		v.fireEvent('protocolrequestchanged', protocolId, protocolRequestId, oldProtocolRequestId);
	},

	onProtocolRequestDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.protocol.request.prompt.DELETE_REQUEST,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						protocolRequestId: vm.get('protocolRequestId'),
						changeTimestamp: vm.get('protocolRequestData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'protocolRequest/deleteProtocolRequest.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								if (v.hasListener("datachanged")) {
									v.fireEvent("datachanged");
								}
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});

	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onProtocolFinancingTypeSelect: function (combo, record) {
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			const me = this,
				v = me.getView(),
				vm = v.getViewModel(),
				params = {
					protocolRequestId: vm.get('protocolRequestId'),
					protocolFinancingType: BC.utils.RecordUtils.idOf(record),
					changeTimestamp: vm.get('protocolRequestData.changeTimestamp')
				};

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'protocolRequest/modifyProtocolRequestFinancingType.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
				})
				.then(function (result) {
					if (result.success) {
						me.onRefresh();
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onResponsibleUserGroupSelect: function (combo, record) {
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			const me = this,
				v = me.getView(),
				vm = v.getViewModel(),
				params = {
					protocolRequestId: vm.get('protocolRequestId'),
					responsibleUserGroup: BC.utils.RecordUtils.idOf(record),
					changeTimestamp: vm.get('protocolRequestData.changeTimestamp')
				};

			v.setLoading(true);

			BC.utils.RequestUtils
				.ajax({
					url: 'protocolRequest/modifyProtocolRequestResponsibleUserGroup.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params),
				})
				.then(function (result) {
					if (result.success) {
						me.onRefresh();
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},


	openSaveChangeRequestDialog: function () {
		const me = this,
			vm = this.getViewModel(),
			params = {
				protocolRequestId: vm.get('protocolRequestId')
			},
			dialog = this.getView().getSaveChangeRequestDialog();

		dialog.show();
		dialog.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {

				/** @type {PSAFS.protocol.request.ProtocolRequestDetailOTO} */
				const data = result.data;
				if (result.success) {
					vm.set('saveChangeRequestDialogData', data);
					me.getStore('availableStateListStore').loadRawData(data.availableProtocolRequestStateList);
					const messageBox = dialog.down('box[name=messageBox]');
					if (data.protocolRequestState) {
						messageBox.setHtml(data.protocolRequestState.message || '');
					} else {
						messageBox.setHtml('');
					}
				}
			}).always(dialog.setLoading.bind(dialog, false))
			.done();
	},

	/* HPTASK simon.kohout 24.10.2023 16:42 refactor "skipped business rules" to "skipped messages" */
	onModifyProtocolRequestState: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			saveChangeRequestDialogData = vm.get('saveChangeRequestDialogData'),
			params = {
				protocolRequestId: vm.get('protocolRequestId'),
				protocolRequestState: BC.utils.RecordUtils.idOf(vm.get('saveChangeRequestDialogData.protocolRequestState')),
				responsibleUserGroup: BC.utils.RecordUtils.idOf(vm.get('saveChangeRequestDialogData.responsibleUserGroup')),
				changeTimestamp: vm.get('saveChangeRequestDialogData.changeTimestamp'),
				comment: vm.get('saveChangeRequestDialogData.comment')
			},
			skippedValidationMessageList = vm.get('skippedValidationMessageList');

		if (skippedValidationMessageList && skippedValidationMessageList.length > 0) {
			params.skippedValidationMessageList = skippedValidationMessageList;
		}

		if (saveChangeRequestDialogData.opportunityData.opportunitySupported) {
			this.getOpportunityDialog().setOpportunityData(saveChangeRequestDialogData.opportunityData);
			this.getOpportunityDialog().setCallback(function (opportunityId) {
				params.opportunityId = opportunityId;
				this.lookupController().doModifyProtocolRequestState(params);
			})
			this.getOpportunityDialog().show();

		} else {
			params.opportunityId = null;
			this.doModifyProtocolRequestState(params);
		}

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

	doModifyProtocolRequestState: function (params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dialog = v.getSaveChangeRequestDialog();


		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/modifyProtocolRequestState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {

				if (result.success) {
					/** @type {PSAFS.protocol.request.ProtocolRequestStateModificationResultOTO} */
					const data = result.data;
					if (data.success) {
						v.fireEvent('datachanged', vm.get('saveChangeRequestDialogData.protocolRequestState'));
					} else {
						if (data.message === null) {
							if (data.skippableMessageList && data.skippableMessageList.length > 0) {
								me.showSkippableMessageList(data.skippableMessageList);
							}
						} else {
							BC.utils.MessageUtils.showMsgBox(
								{
									msg: data.message.text,
									type: data.message.messageType
								},
								Ext.emptyFn
							);
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
		dialog.hide();
	},

	/**
	 * @param {PSAFS.common.SkippableMessageOTO[]} skippableMessageList
	 * @param {number} skippableMessageListPosition
	 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedRuleTypeList
	 */
	showSkippableMessageList: function (skippableMessageList, skippableMessageListPosition = 0, confirmedRuleTypeList = []) {
		let me = this;
		if (skippableMessageList.length > skippableMessageListPosition) {
			let msg = skippableMessageList[skippableMessageListPosition];
			if (msg.skippable) {
				Ext.Msg.show({
					title: msg.messageType.text,
					message: msg.text,
					buttons: Ext.Msg.YESNO,
					icon: BC.Msg[msg.messageType.id],
					fn: function (btn) {
						if (btn === 'yes') {
							confirmedRuleTypeList.push(msg.messageCode);
							me.showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedRuleTypeList);
						} else if (btn === 'no') {
							me.getViewModel().set('skippedValidationMessageList', []);
						}
					}
				});
			} else {
				BC.utils.MessageUtils.showMsgBox(
					{
						msg: msg.text,
						type: msg.messageType.id
					}, function () {
						me.showSkippableMessageList(skippableMessageList, skippableMessageListPosition + 1, confirmedRuleTypeList);
					});
			}
		} else if (skippableMessageListPosition > 0 && confirmedRuleTypeList.length === skippableMessageList.length) {
			me.getViewModel().set('skippedValidationMessageList', confirmedRuleTypeList);
			me.onModifyProtocolRequestState();
		} else {
			me.getViewModel().set('skippedValidationMessageList', []);
		}
	},

	onSaveChangeRequestDialogClose: function () {
		const v = this.getView();
		v.getSaveChangeRequestDialog().hide();
	},

	onModifyRequestBtnClick: function () {
		/** @type {Ext.app.ViewModel} */
		const dialog = this.getView().getModifyRequestDialog(),
			vm = this.getViewModel();

		dialog.show();
		dialog.initDialog(vm.get('protocolRequestId'));
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onSaveDialogProtocolRequestStateSelect: function (combo, record) {
		const messageBox = combo.up('bcFormDialogWindow').down('box[name=messageBox]'),
			message = (record) ? record.get('message') : '';
		messageBox.setHtml(message);
	},

	/**
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {
		const view = this.getView();

		if (view.hasListener('datachanged')) {
			view.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh();
	},

	onRefreshRequest: function () {
		this.onRefresh();
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.tab.TabPanel} slaveTab
	 * @param {String} oldMode
	 */
	onActiveSubTabModeChange: function (mode, slaveTab, oldMode) {
		let loadingParam = (mode === BC.utils.BehaviorUtils.modes.view)
			? false
			: { useMsg: false };
		this.getView().down('psafsHeaderContainer').setLoading(loadingParam);
		this.getView().down('toolbar').setLoading(loadingParam);
	},

	scoringPointsPointRenderer: function (value) {
		if (Ext.isEmpty(value)) {
			return '';
		}
		return '<b>' + value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.totalPointCount.name] + '</b>' + ' (' + value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.pointList.name][0] + '/' + value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.pointList.name][1] + ')';
	},

	scoringPointsGLevelRenderer: function (value) {
		if (Ext.isEmpty(value) || Ext.isEmpty(value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.scoringLevel.name])) {
			return '';
		}
		return '<b>' + value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.scoringLevel.name] + '</b>';
	},

	scoringPointsRequestCodeRenderer: function (value) {
		if (Ext.isEmpty(value) || Ext.isEmpty(value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolRequestCode.name])) {
			return '';
		}
		if (BC.utils.BehaviorUtils.isEnabled(value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolRequestViewingPermissionLevel.name])) {
			return BC.utils.LinkUtils.generateLink(value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolRequestCode.name], function () {
				PSAFS.MainTabPanel.openProtocolRequestDetailTab(
					value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolId.name],
					value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolRequestId.name]
				);
			});
		} else {
			return value[PSAFS.modelGen.protocol.request.ProtocolRequestSolicitationScoringInfoOTOModel.metadata.protocolRequestCode.name];
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onUpdateScoringPointsClick: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			message = PSAFS.i18n.text.view.protocol.detail.request.ProtocolRequestSubTab.fieldset.button.update.CONFIRMATIONMESSAGE,
			protocolRequestId = vm.get('protocolRequestId');

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, message,
			function (choice) {
				if (choice === 'yes') {
					let params = {
						protocolRequestId: protocolRequestId
					}

					v.setLoading(true);
					BC.utils.RequestUtils
						.ajax({
							url: 'protocolRequest/adoptProtocolRequestSolicitationScoring.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							/** @type {PSAFS.protocol.request.ProtocolRequestScoringAdoptionResultOTO} */
							const data = result.data;

							if (data.success) {
								data.protocolRequestId === protocolRequestId
									? v.fireEvent('datachanged')
									: v.fireEvent('protocolrequestchanged', data.protocolId, data.protocolRequestId, protocolRequestId);
							} else {
								if (!Ext.isEmpty(data))
								BC.utils.MessageUtils.showWarning(data.message);
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

});