/**
 * Bonus Detail Base Data Sub Tab Controller
 *
 * @author bretislav.kindl
 * @since 04.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsBonusDetailBaseDataSubTabController',

	requires: [
		'BC.i18n',
		'BC.model.KeyValueModel',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.bonus.base.ChangedBonusBaseDataITOModel',
		'PSAFS.modelGen.bonus.base.NewBonusITOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		let params,
			url;

		v.setLoading(true);

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create) {
			url = 'bonus/readBonusBaseDataForNew.json';
			params = { customerId: vm.get('customerId') };
		} else {
			url = 'bonus/readBonusBaseData.json';
			params = { bonusId: vm.get('bonusId') };
		}

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.base.BonusBaseDataOTO} */
				const data = result.data;

				if (result.success === true && data) {
					Ext.suspendLayouts();
					vm.set('bonusBaseData', data);
					vm.getStore('bonusRecipientTypeStore').loadRawData(data.availableBonusRecipientBonusTypeList);
					vm.notify();
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 */
	onMarketSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
				vm.set('bonusBaseData.mandant', null);
				vm.set('bonusBaseData.bonusOwnerArea', Ext.create('BC.model.KeyValueModel'));
				vm.set('bonusBaseData.bonusState', null);
				vm.set('bonusBaseData.referenceDateType', null);
			}
			me.validateBonusAttributes();
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 */
	onMandantSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
				vm.set('bonusBaseData.bonusOwnerArea', Ext.create('BC.model.KeyValueModel'));
				vm.set('bonusBaseData.bonusState', null);
				vm.set('bonusBaseData.referenceDateType', null);
			}
			me.validateBonusAttributes();
		}
	},

	onBonusOwnerSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
				vm.set('bonusBaseData.bonusState', null);
				vm.set('bonusBaseData.referenceDateType', null);
			}
			me.validateBonusAttributes();
		}
	},

	onBonusTypeSelected: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			me.validateBonusAttributes();
			if (Ext.isEmpty(vm.get('bonusBaseData.bonusOwnerArea'))) {
				vm.set('bonusBaseData.bonusOwnerArea', Ext.create('BC.model.KeyValueModel'));
			}
		}
	},

	onBonusStateSelect: function (combo) {
		const me = this;
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			me.validateBonusAttributes();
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

	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @private
	 * @returns {PSAFS.bonus.base.NewBonusITO}
	 */
	createNewBonusITO: function () {
		const vm = this.getViewModel(),
			bonusBaseData = vm.get('bonusBaseData');

		/** @type {PSAFS.protocol.base.NewProtocolITO} */
		let r = BC.utils.RecordUtils.getByTOMetadata(bonusBaseData, PSAFS.modelGen.bonus.base.NewBonusITOModel.metadata);
		r.customerId = vm.get('customerId');
		return r;
	},

	/**
	 * @private
	 * @returns {PSAFS.bonus.base.ChangedBonusBaseDataITO}
	 */
	createChangedBonusBaseDataITO: function () {
		const vm = this.getViewModel(),
			bonusBaseData = vm.get('bonusBaseData');

		/** @type {PSAFS.bonus.base.ChangedBonusBaseDataITO} */
		let r = BC.utils.RecordUtils.getByTOMetadata(bonusBaseData, PSAFS.modelGen.bonus.base.ChangedBonusBaseDataITOModel.metadata);
		return r;
	},

	onSave: function () {
		const me = this,
			v = me.getView();

		this.validateBonusAttributes();

		if (!v.isValid()) {
			return;
		}

		const vm = me.getViewModel(),
			isCreate = (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create),
			params = ((isCreate)
				? this.createNewBonusITO()
				: this.createChangedBonusBaseDataITO()),
			url = (isCreate)
				? 'bonus/createBonus.json'
				: 'bonus/updateBonusBaseData.json';

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					if (isCreate) {
						/** @type {PSAFS.bonus.base.BonusCreationResultOTO} */
						const data = result.data;
						v.fireEvent('createNewBonusResult', v, data);
					} else {
						/** @type {PSAFS.bonus.base.BonusModificationResultOTO} */
						const data = result.data;
						PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
						if (v.hasListener('datachanged')) {
							v.fireEvent('datachanged');
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	validateBonusAttributes: function () {
		const me = this,
			v = me.getView(),
			vm = this.getViewModel();

		vm.notify();
		if (!this.lookupReference('validSinceField').isValid() || !this.lookupReference('validUntilField').isValid()) {
			return;
		}

		const params = {
			marketId: BC.utils.RecordUtils.idOf(vm.get('bonusBaseData.market')),
			mandantId: BC.utils.RecordUtils.idOf(vm.get('bonusBaseData.mandant')),
			bonusId: vm.get('bonusBaseData.bonusId'),
			bonusOwnerAreaId: BC.utils.RecordUtils.idOf(vm.get('bonusBaseData.bonusOwnerArea')),
			bonusType: vm.get('bonusBaseData.bonusType'),
			bonusState: vm.get('bonusBaseData.bonusState')
		};

		//check mandatory fields
		if (!params.marketId || !params.mandantId || !params.bonusType) {
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/validateBonusAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {
					/** @type {PSAFS.bonus.base.BonusValidationResultOTO} */
					const data = result.data;
					vm.set('bonusBaseData.paymentDateFieldPermissionLevel', data.paymentDateFieldPermissionLevel);
					vm.set('bonusBaseData.totalAmountFieldPermissionLevel', data.totalAmountFieldPermissionLevel);
					vm.notify();
					v.isValid();
					if (!result.data.success) {
						BC.utils.MessageUtils.showWarning(result.data.message);
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});