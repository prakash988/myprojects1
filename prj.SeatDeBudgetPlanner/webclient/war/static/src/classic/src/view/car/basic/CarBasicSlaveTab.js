/**
 * "Car order" slaveTab
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.basic.CarBasicSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpCarBasicSlaveTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.utils.CommonUtils',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarBasicDataOTOModel',
		'SDBP.view.car.basic.CarBasicSlaveTabController',
		'SDBP.view.car.basic.CarBasicSlaveTabViewModel'
	],

	controller: 'sdbpCarBasicSlaveTabController',
	viewModel: { type: 'sdbpCarBasicSlaveTabViewModel' },

	title: SDBP.i18n.text.car.basic.CarBasicSlaveTab.TITLE,

	listeners: {
		render: 'onRefresh'
	},

	// We need this so the field sets can be auto adjusted to the same height
	layout: 'vbox',

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'basicData',
			requiredFieldMarker: false,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			scrollable: true,
			defaults: {
				xtype: 'fieldset',
				minWidth: 330,
				margin: '0 16 0 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 130
				}
			},
			items: (function () {
				const meta = SDBP.modelGen.car.CarBasicDataOTOModel.metadata;
				return [
					{

						items: [
							{
								metadata: meta.vin,
								fieldLabel: SDBP.i18n.text.car.basic.field.VIN
							},
							{
								metadata: meta.commissionNumber,
								fieldLabel: SDBP.i18n.text.car.basic.field.KOM
							},
							{
								metadata: meta.commissionYear,
								fieldLabel: SDBP.i18n.text.car.basic.field.COMMISSION_YEAR
							},
							{
								metadata: meta.carLineCode,
								fieldLabel: SDBP.i18n.text.car.basic.field.CARLINECODE
							},
							{
								metadata: meta.carLineName,
								fieldLabel: SDBP.i18n.text.car.basic.field.CARLINENAME
							},
							{
								metadata: meta.carLineGroupName,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_LINE_GROUP_NAME
							},
							{
								metadata: meta.carModelCode,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_MODEL_CODE
							},
							{
								metadata: meta.carModelName,
								fieldLabel: SDBP.i18n.text.car.basic.field.MODEL
							},
							{
								metadata: meta.carModelYear,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_MODEL_YEAR,
							},
							{
								metadata: meta.carColorCode,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_COLOR_CODE,
							},
							{
								metadata: meta.carColorName,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_COLOR_NAME,
							}
						]
					},
					{
						items: [
							{
								metadata: meta.specialCarModelName,
								fieldLabel: SDBP.i18n.text.car.basic.field.SPECIAL_CAR_MODEL_NAME,
							},
							{
								metadata: meta.carEquipmentLineCode,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_EQUIPMENT_LINE_CODE,
							},
							{
								metadata: meta.carEquipmentLineName,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_EQUIPMENT_LINE_NAME,
							},
							{
								metadata: meta.carMotorCode,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_MOTOR_CODE,
							},
							{
								metadata: meta.carMotorName,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_MOTOR_NAME,
							},
							{
								metadata: meta.carFuelType,
								fieldLabel: SDBP.i18n.text.car.basic.field.CAR_FUEL_TYPE,
								renderer: BC.utils.CommonUtils.keyValueItemRenderer()
							}
						]
					},
					{
						items: [
							{
								labelWidth: 160,
								metadata: meta.transshipPointName,
								fieldLabel: SDBP.i18n.text.car.basic.field.TRANSSHIPPOINTNAME,
							},
							{
								labelWidth: 160,
								metadata: meta.nadinActions,
								fieldLabel: SDBP.i18n.text.car.basic.field.NADINACTIONS,
							},
							{
								metadata: meta.prCodes,
								fieldLabel: SDBP.i18n.text.car.basic.field.PRCODES,
								labelStyle: 'vertical-align: top;',
								isTextNoWrap: false,
								labelWidth: 160
							}
						]
					}
				];
			})()
		}
	]
});
