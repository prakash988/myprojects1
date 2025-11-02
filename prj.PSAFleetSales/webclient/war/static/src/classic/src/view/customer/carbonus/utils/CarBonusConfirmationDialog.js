/**
 * Car Bonus Confirmation Dialog
 *
 * @author adam.dressler
 * @since 21.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CarBonusConfirmationDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarBonusConfirmationDialog',

	requires: [
		'BC.component.form.DisplayField',
		'BC.i18n',
		'BC.utils.DateUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel',
		'PSAFS.modelGen.car.ExternalCarInfoOTOModel'
	],

	modal: true,

	title: PSAFS.i18n.text.car.title.CONFIRMCREATIONTITLE,

	layout: 'fit',

	width: 400,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'carBonusRecord',
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bbar: [
			'->',
			PSAFS.component.Button.createButtonSave({
				text: BC.i18n.text.common.item.trueText.TEXT,
				handler: 'onCarBonusConfirm',
				iconCls: 'fa fa-check'
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: null,
				text: BC.i18n.text.common.item.falseText.TEXT,
				handler: 'onCarBonusConfirmCancel',
				iconCls: 'fa fa-times'
			})
		],
		defaults: {
			xtype: 'bcDisplayField',
			labelWidth: 150
		},
		items: [
			{
				fieldLabel: PSAFS.i18n.text.car.field.label.SALESCONTRACTDATUM,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.salesContractDate,
				renderer: BC.utils.DateUtils.dateRenderer()
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.CUSTOMERCONTRACTCARMODEL,
				name: 'customerContractCarModel',
				isFormField: false,
				tooltip: true,
				bind: {
					value: '{carBonusRecord.customerContractCarModel.text}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.dealer.field.label.DEALER,
				name: 'dealer',
				isFormField: false,
				tooltip: true,
				bind: {
					value: '{carBonusRecord.dealer.text}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.DISCOUNT,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.discount,
				renderer: 'stringRenderer'
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.BONUS,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.bonus,
				renderer: 'stringRenderer'
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.EMPLOYEECERTIFICATENUMBER,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.employeeCertificateNumber,
				renderer: 'stringRenderer'
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.ORDERNUMBER,
				metadata: PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.orderNumber,
				isFormField: false,
				bind: {
					value: '{carBonusRecord.' +
						PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
						PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.orderNumber.name + '}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.car.dlg.field.label.VIN,
				isFormField: false,
				bind: {
					value: '{carBonusRecord.' +
						PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
						PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.vin.name + '}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.car.field.label.EXTERNALLICENCEPLATE,
				isFormField: false,
				bind: {
					value: '{carBonusRecord.' +
						PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
						PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.licencePlate.name + '}'
				}
			},
			{
				fieldLabel: PSAFS.i18n.text.car.field.label.EXTERNALREGISTRATIONDATE,
				isFormField: false,
				bind: {
					value: '{carBonusRecord.' +
						PSAFS.modelGen.car.CarBonusApplicationDetailOTOModel.metadata.externalCar.name + '.' +
						PSAFS.modelGen.car.ExternalCarInfoOTOModel.metadata.registrationDate.name + '}'
				},
				renderer: BC.utils.DateUtils.dateRenderer()
			}
		]
	}
});