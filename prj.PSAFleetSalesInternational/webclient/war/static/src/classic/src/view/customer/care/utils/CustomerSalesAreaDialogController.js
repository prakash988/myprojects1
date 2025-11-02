/**
 * Customer sales area dialog controller
 *
 * @author simon.kohout
 * @since 07.12.2020
 */
Ext.define('PSAFS.view.customer.care.utils.CustomerSalesAreaDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerSalesAreaDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.customer.CustomerSalesAreaMandantOTOModel'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.customer.CustomerSalesAreaAssigmentOTOModel',
		'PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel'
	],


	openSalesArea: function (record, excludedMarketMandantIList) {
		const v = this.getView(),
			vm = this.getViewModel();

		vm.set('salesAreaDlgMode', BC.utils.BehaviorUtils.modes.edit);
		vm.set('salesAreaAssigmentType', record.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.assigmentType.name));
		vm.set('mandantSelection', record.get(PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.mandant.name))
		vm.set('salesAreaData', record.getData());
		vm.set('excludedMarketMandantIList', excludedMarketMandantIList)

		v.show();
	},

	openNewSalesArea: function (excludedMarketMandantIList) {
		const v = this.getView(),
			vm = this.getViewModel();

		vm.set('salesAreaData', null);
		vm.set('salesAreaDlgMode', BC.utils.BehaviorUtils.modes.create);
		vm.set('excludedMarketMandantIList', excludedMarketMandantIList);

		v.show();
	},

	onSalesAreaModification: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			data = vm.get('salesAreaData'),
			updatedRecord = Ext.create('PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel', data);

		v.fireEvent('dataChanged', updatedRecord);
		v.close();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSalesAreaModificationCancel: function (component, e) {
		this.getView().close();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onMandantSelect: function (combo, record) {
		const v = this.getView(),
			vm = this.getViewModel(),
			data = record.get(PSAFS.modelGen.customer.CustomerSalesAreaMandantOTOModel.metadata.customerSalesAreaItem.name);

		if (data) {
			vm.set('salesAreaData', data);
			vm.set('salesAreaAssigmentType', data[PSAFS.modelGen.customer.CustomerSalesAreaItemOTOModel.metadata.assigmentType.name]);
		}

	},


	onSalesAreaTypeChange: function (cocomponent, record) {
		if (!record || record.id === null) {
			return;
		}

		const vm = this.getViewModel();

		/**  @type { PSAFS.customer.CustomerSalesAreaItemOTO} */
		let data = vm.get('salesAreaData');


		if (record && record.id === PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.MANUALLY.name) {
			data = Ext.apply(data, data.preferredSalesArea || BC.utils.RecordUtils.getByTOMetadata({}, PSAFS.modelGen.customer.CustomerSalesAreaAssigmentOTOModel.metadata));
			data.assigmentType = record;
		} else {
			if (data.salesArea) {
				data = Ext.apply(data, data.salesArea);
			} else {
				const mandant = data.mandant;
				data = Ext.apply(data, BC.utils.RecordUtils.getByTOMetadata({}, PSAFS.modelGen.customer.CustomerSalesAreaAssigmentOTOModel.metadata));

				data.mandant = mandant;
				data.assigmentType = record;
			}
			data.preferredSalesArea = null;
		}
		vm.set('salesAreaData', data);
	},

	onPreferredSalesAreaSelect: function (combo, record) {
		if (!record) {
			return;
		}

		const me = this,
			vm = me.getViewModel(),
			data = vm.get('salesAreaData'),
			/**
			 * @type { PSAFS.customer.CustomerSalesAreaItemOTO}
			 */
			updatedData = Ext.apply(data, record.getData());

		updatedData.preferredSalesArea = record.getData();

		vm.set('salesAreaData', updatedData);
	}

});