/**
 * PrizeModificationDialog Controller
 *
 * @author vladislav.kostka
 * @since 24. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.PrizeModificationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscPrizeModificationDialogController',

	requires: [
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.ComponentConstants',
		'BC.utils.RecordUtils',
		'BC.modelGen.KeyValueOTOModel',
		'BC.utils.ComponentConstants',
		'BC.utils.RequestUtils',
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.prize.PrizeITOModel'
	],

	uses: [
		'BC.utils.GridUtils'
	],


	onCropDialogShow: function (dlg) {
		dlg.show();
	},

	onShow: function (id) {
		var me = this,
			vm = me.getViewModel(),
			view = me.getView();

		id = id || view.prizeId;
		vm.set('prizeId', id);

		view.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'prize/readPrizeModificationData.json',
				params: { prizeId: id },
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				view.setMasked(false);
				/** @type {SDSC.prize.PrizeModificationDataOTO}*/
				var data = result.data;
				if (result.success) {
					vm.set('prizeData', data);
					vm.set('defPrizeCount', data.prizeCount);
					vm.set('defSalesmanId', data.salesman ? data.salesman.id : null);
					vm.set('defRefused', data.prizeRefused);
					vm.set('dateWonAt', (data.wonAt && Ext.isString(data.wonAt)) ? Ext.Date.parse(data.wonAt, BC.utils.ComponentConstants.dateFormat.dateTime) : null);
					vm.set('salesmanSelection', data.salesman ? Ext.create(BC.modelGen.KeyValueOTOModel, data.salesman) : null);
					view.down('bcFormPanel').setValues(result.data);
					vm.notify();
				}
			})
			.done();
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			prizeListStore = vm.get('prizeListStore'),
			params = this.createPrizeITO();

		params.sort = BC.utils.GridUtils.filter.encodeSorters(prizeListStore.getSorters().items);
		params.simpleCriteria = this.createSimpleCriteria();
		params.filterSalesmanId = vm.get('filterSalesmanId');
		params.recordCount = vm.get('prizeListStore').getPageSize();
		params.startIndex = 1;

		if (params) {
			v.setMasked(true);
			BC.utils.RequestUtils
				.ajax({
					url: 'prize/modifyPrize.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					/** @type {SDSC.prize.PrizeModificationResultOTO} data */
					v.setMasked(false);
					var data = result.data.prizeRecordPosition;
					if (result.success && data) {
						if (data.isRecordFound) {
							v.fireEvent('recordposition', data);
						}
						v.destroy();
					}
				})
				.done();
		}
	},

	/**
	 * @private
	 * @return {string}
	 */
	createSimpleCriteria: function () {
		var vm = this.getViewModel(),
			active = vm.get('filterActive'),
			year = vm.get('filterYear'),
			r = '{"operator":"AND","criteria":[';

		if (active !== null) {
			r += '{"operator":"EQUALS","fieldName":"active","dataType":"boolean","value":' + active + '}';
		}
		if (active !== null && year !== null) {
			r += ', '
		}
		if (year !== null) {
			r += '{"operator":"EQUALS","fieldName":"year","dataType":"integer","value":' + year + '}';
		}

		r += ']}';

		return r;
	},

	/**
	 * @return {SDSC.prize.PrizeITO}
	 */
	createPrizeITO: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			defPrizeCount = vm.get('defPrizeCount'),
			currSalesman = vm.get('salesmanSelection'),
			/** @type {SDSC.prize.PrizeModificationDataOTO}*/
			formData = v.down('bcFormPanel').getValues(),
			/** @type {SDSC.prize.PrizeModificationDataOTO}*/
			prizeData = Ext.apply(vm.get('prizeData'), formData),
			metadata = SDSC.modelGen.prize.PrizeITOModel.metadata;


		if (currSalesman) {
			prizeData.salesman = currSalesman;
		}

		if (currSalesman && currSalesman.id && !formData.wonAt) {
			return null;
		}

		if (!currSalesman && formData.wonAt) {
			return null;
		}

		if (formData.prizeCount < 1 && formData.prizeCount > defPrizeCount) {
			return null;
		}

		/**
		 * @type {SDSC.prize.PrizeITO}
		 */
		var r = BC.utils.RecordUtils.getByTOMetadata(prizeData, metadata);

		if (!r.prizeRefused) {
			r.prizeRefused = false;
		}
		if (!r.active) {
			r.active = false;
		}

		return r;
	},

	onSalesmanSelection: function (combo, selection) {
		if (combo.hasFocus) {
			if (combo.getSelection()) {
				combo.setTooltip(combo.getSelection().get('text'));
			}
		} else {
			var tooltip = combo.lookupViewModel().get('salesmanGroupDefinitionName');
			tooltip = tooltip ? ' - ' + tooltip : '';
			if (combo.getSelection()) {
				combo.setTooltip(combo.getSelection().get('text') + tooltip)
			}
		}

		var v = this.getView(),
			vm = this.getViewModel(),
			isPrizeRefusedModificationPermissionLevel = vm.get('prizeData.isPrizeRefusedModificationPermissionLevel'),
			/** @type {SDSC.prize.PrizeModificationDataOTO}*/
			formData = v.down('bcFormPanel').getValues(),
			defPrizeCount = vm.get('defPrizeCount'),
			defSalesmanId = vm.get('defSalesmanId'),
			refusedCmp = v.lookupReference('refRefused');

		if (refusedCmp && BC.utils.BehaviorUtils.isEnabled(isPrizeRefusedModificationPermissionLevel)) {
			refusedCmp.setDisabled((selection != defSalesmanId) || (formData.prizeCount != defPrizeCount));
		}
	},

	onPrizeChange: function (cmp, value) {
		var v = this.getView(),
			vm = this.getViewModel(),
			isPrizeRefusedModificationPermissionLevel = vm.get('prizeData.isPrizeRefusedModificationPermissionLevel'),
			defPrizeCount = vm.get('defPrizeCount'),
			defSalesmanId = vm.get('defSalesmanId'),
			selection = vm.get('salesmanSelection'),
			refusedCmp = v.lookupReference('refRefused');

		if (refusedCmp && selection && BC.utils.BehaviorUtils.isEnabled(isPrizeRefusedModificationPermissionLevel)) {
			refusedCmp.setDisabled(value != defPrizeCount || selection.id != defSalesmanId);
		}
	},

	onRefusedChange: function (cmp, value) {
		var v = this.getView(),
			vm = this.getViewModel(),
			prizeCountModificationPermissionLevel = vm.get('prizeData.prizeCountModificationPermissionLevel'),
			prizeSalesmanModificationPermissionLevel = vm.get('prizeData.prizeSalesmanModificationPermissionLevel'),
			defRefused = vm.get('defRefused'),
			prizeCountCmp = v.lookupReference('refPrizeCount'),
			salesmanCmp = v.lookupReference('refSalesman');

		if (prizeCountCmp && salesmanCmp) {
			if (BC.utils.BehaviorUtils.isEnabled(prizeCountModificationPermissionLevel)) {
				prizeCountCmp.setDisabled(value != defRefused);
			}
			if (BC.utils.BehaviorUtils.isEnabled(prizeSalesmanModificationPermissionLevel)) {
				salesmanCmp.setDisabled(value != defRefused);
			}
		}
	}
});