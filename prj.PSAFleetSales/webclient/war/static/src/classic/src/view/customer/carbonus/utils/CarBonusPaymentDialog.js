/**
 *
 * @author adam.dressler
 * @since 16.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CarBonusPaymentDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsCarBonusPaymentDialog',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.data.GridStore',
		'BC.utils.ClassicGridUtils',
		'BC.utils.ComponentConstants',
		'Ext.data.proxy.Memory',
		'Ext.grid.column.RowNumberer',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationPaymentOTOModel'
	],

	title: PSAFS.i18n.text.car.title.PAYMENTHISTORY,

	width: 400,
	height: 175,

	listeners: {
		show: function () {
			var vm = this.lookupViewModel(),
				store = this.down('bcGridPanel').getStore(),
				carBonusApplicationId = this.data.carBonusApplicationId,
				paymentType = this.data.paymentType;

			BC.utils.RequestUtils
				.ajax({
					url: 'car/readCarBonusApplicationPaymentList.json',
					tContext: vm.get('tContext'),
					params: {
						carBonusApplicationId: carBonusApplicationId,
						paymentType: paymentType
					},
					context: {
						mandantContext: vm.get('mandantContext')
					}
				})
				.then(function (result) {
					var data = result.data;
					if (result.success && data) {
						store.setData(data)
					}
				}).done();
		}
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonClose({
			handler: function () {
				this.up('psafsCarBonusPaymentDialog').hide();
			}
		})
	],

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			store: {
				type: 'bcGridStore',
				model: 'PSAFS.modelGen.car.CarBonusApplicationPaymentOTOModel',
				proxy: {
					type: 'memory'
				}
			},
			columns: function () {
				var metaData = PSAFS.modelGen.car.CarBonusApplicationPaymentOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					{ xtype: 'rownumberer' },
					getCol({
						text: PSAFS.i18n.text.car.field.label.AMOUNT,
						tooltip: PSAFS.i18n.text.car.field.label.AMOUNT,
						format: BC.utils.ComponentConstants.numberFormat.decimalEuro,
						cellTooltip: true,
						flex: 1,
						metadata: metaData.amount
					}),
					getCol({
						text: PSAFS.i18n.text.car.field.label.PAYMENTDATE,
						tooltip: PSAFS.i18n.text.car.field.label.PAYMENTDATE,
						flex: 1,
						cellTooltip: true,
						metadata: metaData.paymentDate
					}),
					getCol({
						text: PSAFS.i18n.keys.car.field.label.PAYMENTNUMBER,
						tooltip: PSAFS.i18n.keys.car.field.label.PAYMENTNUMBER,
						flex: 1,
						cellTooltip: true,
						metadata: metaData.paymentNumber
					})
				]
			}
		}
	]
});