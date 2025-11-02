/**
 * Scoring Group SubTab Controller
 *
 * @author ilja.meleskevic
 * @since 21/08/2023
 */
Ext.define('PSAFS.view.protocol.scoringGroup.detail.baseData.ScoringGroupBaseDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsScoringGroupBaseDataSubTabController',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.RadioGroup',
		'BC.utils.BehaviorUtils',
		'BC.utils.NumberUtils',
		'Ext.form.FieldSet',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.NewScoringGroupITOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeITOModel',
		'PSAFS.view.protocol.scoringGroup.detail.baseData.protocolTypeDialog.ProtocolTypeDialog'
	],
	uses: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.scoring.ChangedScoringGroupBaseDataITOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel',
		'PSAFS.modelGen.protocol.scoring.ScoringGroupValidationAttributesITOModel'
	],

	/**
	 * @private
	 */
	refreshPending: false,

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			tabMode = vm.get('scoringGroupTabMode'),
			url = (vm.get('scoringGroupTabMode') === BC.utils.BehaviorUtils.modes.create)
				? 'scoringGroup/readScoringGroupBaseDataForNew.json'
				: 'scoringGroup/readScoringGroupBaseData.json';

		v.setLoading(true);

		let params = { scoringGroupId: vm.get('scoringGroupId') };

		this.refreshPending = true;
		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.scoring.ScoringGroupBaseDataOTO} data */
				const data = result.data;

				if (result.success) {
					vm.set('scoringGroupBaseData', data);
					vm.set('mandantFieldPermissionLevel', data.mandantFieldPermissionLevel);
					vm.set('isScoringMatrixWarningHidden', true);

					vm.getStore('protocolTypeListStore').loadData(data.protocolTypeList);
					me.renderPromoCodeSelectionTypeRadioGroup();
					me.isDragEnabled(tabMode);

					me.getViewModel().set('skippedValidationMessageList', []);
				}

			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Object} newValue
	 */
	onMarketSelect: function (combo, newValue) {
		const me = this,
			vm = me.getViewModel(),
			protocolTypeListStore = me.getStore('protocolTypeListStore');

		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('scoringGroupBaseData.market', newValue.data);
				vm.set('scoringGroupBaseData.marketCode', newValue.data.marketCode);
				vm.set('scoringGroupBaseData.mandant', null);
				vm.set('scoringGroupBaseData.mandantCode', null);
				vm.set('scoringGroupBaseData.carModelSet', null);
				vm.set('scoringGroupBaseData.defaultProtocolValidityType', null);
				protocolTypeListStore.removeAll();
				this.validateScoringGroupAttributes();
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Object} newValue
	 */
	onMandantSelect: function (combo, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('scoringGroupBaseData.mandant', newValue.data);
				vm.set('scoringGroupBaseData.mandantCode', newValue.data.mandantCode);
				vm.set('scoringGroupBaseData.carModelSet', null);
				vm.set('scoringGroupBaseData.defaultProtocolValidityType', null);
				this.validateScoringGroupAttributes();
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Object} newValue
	 */
	onModelSetSelect: function (combo, newValue) {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('scoringGroupBaseData.carModelSet', newValue.data);
				this.validateScoringGroupAttributes();
			}
		}
	},

	onPromoCodeSelectionTypeChange: function (cmp, newValue) {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			vm.set('scoringGroupBaseData.promoCodeSelectionType', newValue)
		}

	},

	/**
	 * Render Promocode selection RadioGroup
	 */

	renderPromoCodeSelectionTypeRadioGroup: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			scoringGroupSubTabPromocodeContainer = v.lookupReference('scoringGroupSubTabPromocodeContainer'),
			promoCodeSelectionTypeList = vm.get('scoringGroupBaseData.promoCodeSelectionTypeList'),
			promoCodeSelectionTypes = [];

		scoringGroupSubTabPromocodeContainer.removeAll();

		promoCodeSelectionTypeList.forEach((item) => {
			let promocodeSelectionTypeBehavior;

			if (item.fieldPermissionLevel === 'HIDDEN') {
				promocodeSelectionTypeBehavior = BC.utils.BehaviorUtils.behaviors.HIDDEN;
			} else if (vm.get('scoringGroupTabMode') === BC.utils.BehaviorUtils.modes.view) {
				promocodeSelectionTypeBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED
			} else {
				item.fieldPermissionLevel === 'ENABLED'
					? promocodeSelectionTypeBehavior = BC.utils.BehaviorUtils.behaviors.ENABLED
					: promocodeSelectionTypeBehavior = BC.utils.BehaviorUtils.behaviors.DISABLED
			}

			if (item.selected) {
				vm.set('scoringGroupBaseData.promoCodeSelectionType', item.promoCodeSelectionType.id)
			}

			promoCodeSelectionTypes.push(
				{
					boxLabel: item.promoCodeSelectionType.text,
					behavior: promocodeSelectionTypeBehavior,
					inputValue: item.promoCodeSelectionType.id,
					checked: item.selected,
				}
			)
		})
		scoringGroupSubTabPromocodeContainer.add(
			{
				xtype: 'fieldset',
				title: PSAFS.i18n.text.view.protocol.scoringGroup.detail.scoringGroup.ScoringGroupSubTab.fieldset.titlem.PROMOCODE_SELECTION,
				width: 400,
				flex: 1,
				margin: '10 10 10 0',
				items: [
					{
						xtype: 'bcRadioGroup',
						dataPropertyName: BC.ToMetadata.localizedEnumOTO.fields.id.name,
						margin: '6 0 0 0',
						columns: 1,
						vertical: true,
						width: '100%',

						defaults: {
							defaultBindProperty: null,
						},
						listeners: {
							change: 'onPromoCodeSelectionTypeChange'
						},
						items: promoCodeSelectionTypes
					}
				]
			}
		)
	},

	/**
	 *
	 * @param {boolean} value from automaticScoringAllowed checkbox
	 */
	setAutomaticProtocolApprovalValue: function (value) {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			value
				? vm.set('scoringGroupBaseData.automaticProtocolApprovalForDefaultLevelAllowed', true)
				: vm.set('scoringGroupBaseData.automaticProtocolApprovalForDefaultLevelAllowed', false);
			this.validateScoringGroupAttributes();
		}
	},

	validateScoringGroupAttributes: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),

			/**
			 * @type {PSAFS.protocol.scoring.ScoringGroupBaseDataOTO} scoringGroupBaseData
			 */
			scoringGroupBaseData = vm.get('scoringGroupBaseData'),
			params = BC.utils.RecordUtils.getByTOMetadata(scoringGroupBaseData, PSAFS.modelGen.protocol.scoring.ScoringGroupValidationAttributesITOModel.metadata);

		params.scoringGroupProtocolTypeList = me.getScoringGroupProtocolTypeListItoMetadata(PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeITOModel.metadata);


		if (!BC.utils.RecordUtils.idOf(vm.get('scoringGroupBaseData.market')) || !BC.utils.RecordUtils.idOf(vm.get('scoringGroupBaseData.mandant'))) {
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'scoringGroup/validateScoringGroupAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.scoring.ScoringGroupValidationResultOTO} data
				 */
				var data = result.data;

				//if (result.success) {
				let record = vm.get('scoringGroupBaseData');
				Ext.merge(record, data);
				vm.set('scoringGroupBaseData', record);
				vm.notify();
				me.renderPromoCodeSelectionTypeRadioGroup();
				vm.getStore('protocolTypeListStore').loadData(data.protocolTypeList);
				if (data.message) {
					BC.utils.MessageUtils.showMsgBox(data.message);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 */
	onValidPeriodChange: function (field, newValue) {
		if (this.getViewModel().get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid() && this.lookupReference(`${field.referenceKey}`).isValid()) {
				this.getViewModel().set(`scoringGroupBaseData.${field.name}`, newValue);
				this.validateScoringGroupAttributes();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} combo
	 */
	onProtocolValidityChanged: function (combo) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				this.validateScoringGroupAttributes();
			}
		}
	},

	onOpenProtocolTypeDialog: function () {
		const me = this,
			v = me.getView();

		let dlg = v.add({
			xtype: 'psafsProtocolTypeDialog',
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.view,
				}
			},
		});
		dlg.show();
	},

	onScoringGroupBaseConditionSave: function () {
		const me = this,
			vm = me.getViewModel(),
			mode = vm.get('scoringGroupTabMode'),
			form = me.getView().down('bcFormPanel');


		form.validate();

		if (!form.isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.createNewScoringGroup();
		} else {
			me.modifyScoringGroup();
		}
	},

	onScoringGroupBaseConditionEditClick: function () {
		this.getViewModel().set('scoringGroupTabMode', BC.utils.BehaviorUtils.modes.edit);
		this.renderPromoCodeSelectionTypeRadioGroup()

	},

	createNewScoringGroup: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.getScoringGroupItoMetadata(PSAFS.modelGen.protocol.scoring.NewScoringGroupITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'scoringGroup/createScoringGroup.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.protocol.scoring.ScoringGroupModificationResultOTO} */
					const data = result.data;

					if (data.success) {
						vm.set('scoringGroupId', data.scoringGroupId);
						vm.set('scoringGroupTabMode', BC.utils.BehaviorUtils.modes.view);
						vm.notify();
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged', data.scoringGroupId);  // to refresh browse tab
						}
					} else {
						if (data.skippableMessageList && data.skippableMessageList.length > 0) {
							me.showSkippableMessageList(data.skippableMessageList);
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	modifyScoringGroup: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.getScoringGroupItoMetadata(PSAFS.modelGen.protocol.scoring.ChangedScoringGroupBaseDataITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'scoringGroup/modifyScoringGroupBaseData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.protocol.scoring.ScoringGroupModificationResultOTO} */
					const data = result.data;


					if (data.success) {
						vm.set('scoringGroupTabMode', BC.utils.BehaviorUtils.modes.view);
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');  // to refresh browse tab
						}
					} else {
						if (data.skippableMessageList && data.skippableMessageList.length > 0) {
							me.showSkippableMessageList(data.skippableMessageList);
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.common.SkippableMessageOTO[]} skippableMessageList
	 * @param {number} skippableMessageListPosition
	 * @param {BC.LocalizedEnumOTO[]|String[]} confirmedRuleTypeList
	 */
	showSkippableMessageList: function (skippableMessageList, skippableMessageListPosition = 0, confirmedRuleTypeList = []) {
		let me = this,
			vm = me.getViewModel();
		mode = vm.get('scoringGroupTabMode');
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
			vm.set('skippedValidationMessageList', confirmedRuleTypeList);
			if (mode === BC.utils.BehaviorUtils.modes.create) {
				me.createNewScoringGroup();
			} else {
				me.modifyScoringGroup();
			}
		} else {
			me.getViewModel().set('skippedValidationMessageList', []);
		}
	},

	/**
	 * Get Scoring Group Ito Metadata object
	 * @param {PSAFS.modelGen.protocol.scoring.ChangedScoringGroupBaseDataITO} metadata
	 * @return {PSAFS.protocol.scoring.NewScoringGroupITO | PSAFS.protocol.scoring.ChangedScoringGroupBaseDataITO}
	 */

	getScoringGroupItoMetadata: function (metadata) {
		const me = this,
			vm = me.getViewModel(),
			scoringGroupBaseData = vm.get('scoringGroupBaseData'),

			/** @type {PSAFS.protocol.scoring.NewScoringGroupITO | PSAFS.protocol.scoring.ChangedScoringGroupBaseDataITO} */
			params = BC.utils.RecordUtils.getByTOMetadata(scoringGroupBaseData, metadata),
			skippedValidationMessageList = vm.get('skippedValidationMessageList');

		if (skippedValidationMessageList && skippedValidationMessageList.length > 0) {
			params.skippedValidationMessageList = skippedValidationMessageList;
		}

		return params;
	},


	/**
	 * Get Scoring Group Ito Metadata object
	 * @param {Object} metadata
	 */
	getScoringGroupProtocolTypeListItoMetadata: function (metadata) {
		const me = this,
			vm = me.getViewModel(),
			protocolTypeListStore = vm.getStore('protocolTypeListStore');
		/** @type {PSAFS.protocol.scoring.ScoringGroupProtocolTypeITO } */
		let scoringGroupProtocolTypeList = [];

		if (!Ext.isEmpty(protocolTypeListStore.data.items)) {
			protocolTypeListStore.data.items.forEach((item) => {
				scoringGroupProtocolTypeList.push(BC.utils.RecordUtils.getByTOMetadata(item.data, metadata));
			})
		}
		return scoringGroupProtocolTypeList;
	},

	onScoringGroupBaseConditionCancelClick: function () {
		const me = this;

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				me.doEditCancel();
			}
		});
	},

	doEditCancel: function () {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('scoringGroupTabMode') === BC.utils.BehaviorUtils.modes.create) {
			this.onClose();
			PSAFS.MainTabPanel.remove(PSAFS.MainTabPanel.getActiveTab())
			return;
		}

		vm.set('scoringGroupTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.notify();
		this.onRefresh();
	},

	onProtocolTypeRemove: function () {
		const me = this,
			vm = me.getViewModel(),
			protocolTypeListStore = vm.getStore('protocolTypeListStore'),
			selectedRecord = vm.get('selectedRecord');

		protocolTypeListStore.remove(selectedRecord);

		if (protocolTypeListStore.data.items.length === 1) {
			protocolTypeListStore.data.items[0].data.pointsFrom = 0;
		}
		me.checkCellDataValidity();
		this.validateScoringGroupAttributes();
	},


	checkCellDataValidity: function () {
		const me = this,
			vm = me.getViewModel(),
			protocolTypeListStore = vm.getStore('protocolTypeListStore');

		vm.set('isScoringMatrixWarningHidden', true);
		vm.notify();
		let previousRowValue = 0;
		for (let i = 1; i < protocolTypeListStore.data.items.length; i++) {
			const item = protocolTypeListStore.data.items[i].data;


			if (item.pointsFrom <= previousRowValue) {
				vm.set('isScoringMatrixWarningHidden', false);
				vm.notify();
				break;
			}
			previousRowValue = protocolTypeListStore.data.items[i].data.pointsFrom
		}
	},

	isDragEnabled: function (tabMode) {
		const me = this,
			v = me.getView();
		if (tabMode === BC.utils.BehaviorUtils.modes.view) {
			v.down('bcGridPanel').getView().getPlugin('gridviewdragdrop-protocol-type-list').disable();
		}
	},

	onDrop: function () {
		const me = this,
			vm = me.getViewModel(),
			protocolTypeListStore = vm.getStore('protocolTypeListStore'),
			updatedRecords = [];

		protocolTypeListStore.data.items.forEach((storeItem, i) => {
			const record = storeItem.data;

			if (i === 0) {
				record.pointsFrom = 0;
			}

			record.scoringLevel = i + 1;
			this.checkCellDataValidity();
			updatedRecords.push(record);
		})

		protocolTypeListStore.loadData(updatedRecords);
		vm.notify();
	},

	onBeforeCellEdit: function (plugin, cell) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('scoringGroupTabMode') === BC.utils.BehaviorUtils.modes.view || cell.rowIdx < 1) {
			return false;
		}
	},

	onCellEdit: function (plugin, cell) {
		this.checkCellDataValidity();
	},

	/**
	 * @param {String} value
	 * @param metaData
	 * @param {PSAFS.modelGen.protocol.scoring.ScoringGroupProtocolTypeItemOTO} record
	 * @returns {string}
	 */
	scoringMatrixRenderer: function (value, metaData, record) {
		if (this.getStore('protocolTypeListStore').indexOf(record) > 0) {
			metaData.tdCls += ' bc-editable-cell';
		}
		value = BC.utils.NumberUtils.numberFormat(value, BC.utils.NumberUtils.formats.DECIMAL);
		return value
			? ">= " + value
			: '';
	},

	/**
	 * @param {Ext.form.field.Checkbox} component
	 * @param {boolean} newValue
	 * @param {boolean} oldValue
	 */
	onAutomaticScoringAllowedChange: function (component, newValue, oldValue) {
		const me = this,
			vm = me.getViewModel();
		vm.set('scoringGroupBaseData.' + PSAFS.modelGen.protocol.scoring.ScoringGroupBaseDataOTOModel.metadata.automaticScoringAllowed.name, newValue);
		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (!newValue) {
				vm.set('scoringGroupBaseData.minForcedManualSolicitationScoringPointThreshold', null)
			}
		}
		me.setAutomaticProtocolApprovalValue(newValue);
	},

	onModelSetDelete: function (btn) {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('scoringGroupTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			vm.set('scoringGroupBaseData.carModelSet', null);
			vm.notify();
			this.validateScoringGroupAttributes();
		}
	}

});