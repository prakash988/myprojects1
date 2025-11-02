/**
 * "Car order" slaveTab
 *
 * @author rulda
 * @since 21.09.2021
 */
Ext.define('SDBP.view.car.order.CarOrderSlaveTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.sdbpCarOrderSlaveTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.grid.GridPanel',
		'BC.utils.ClassicGridUtils',
		'BC.utils.DateUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDBP.i18n',
		'SDBP.modelGen.car.CarEquipmentOTOModel',
		'SDBP.modelGen.car.CarOrderDataOTOModel',
		'SDBP.view.car.order.CarOrderSlaveTabController',
		'SDBP.view.car.order.CarOrderSlaveTabViewModel'
	],

	controller: 'sdbpCarOrderSlaveTabController',
	viewModel: { type: 'sdbpCarOrderSlaveTabViewModel' },

	title: SDBP.i18n.text.car.order.title.ORDER,

	listeners: {
		render: 'onRefresh'
	},

	layout: 'vbox',

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'orderData',
			requiredFieldMarker: false,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			defaults: {
				xtype: 'container',
				margin: '0 16 0 0',
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				defaults: {
					xtype: 'fieldset',
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					margin: '0 0 16 0',
					defaults: {
						xtype: 'bcDisplayField',
						labelWidth: 150,
						displayFieldConfig: {
							width: 70
						}
					}
				}
			},
			items: (function () {

				const metadata = SDBP.modelGen.car.CarOrderDataOTOModel.metadata,
					labelWidth = 150;

				return [
					{
						width: 350,
						items: [
							{
								items: [
									{
										metadata: metadata.currentDealerNumber,
										fieldLabel: SDBP.i18n.text.car.order.field.CURRENT_DEALER,
									},
									{
										metadata: metadata.currentDealerName,
										margin: '0 0 5 ' + (5 + labelWidth)
									},
									{
										xtype: 'container',
										layout: 'hbox',
										items: [{
											xtype: 'bcDisplayField',
											metadata: metadata.nadinOrderDealerNumber,
											fieldLabel: SDBP.i18n.text.car.order.field.NADIN_ORDER_DEALER,
											labelWidth: labelWidth,
											displayFieldConfig: {
												width: 70
											}
										},
											{
												xtype: 'container',
												flex: 1
											},
											{
												xtype: 'bcDisplayField',
												format: BC.utils.DateUtils.formats.DATE_ONLY,
												metadata: metadata.nadinOrderDate,
												allowTime: false,
												displayFieldConfig: {
													width: 70
												}
											}
										]
									},
									{
										metadata: metadata.nadinOrderDealerName,
										margin: '5 0 0 ' + (5 + labelWidth)
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.orderCancellationDate,
										fieldLabel: SDBP.i18n.text.car.order.field.ORDER_CANCELLATION_DATE
									}
								]
							},
							{
								items: [
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.importerInvoiceDate,
										fieldLabel: SDBP.i18n.text.car.order.field.IMPORTER_INVOICE_DATE
									},
									{
										metadata: metadata.productionWeek,
										fieldLabel: SDBP.i18n.text.car.order.field.PRODUCTION_WEEK
									},
									{
										metadata: metadata.carStatusName,
										fieldLabel: SDBP.i18n.text.car.order.field.CAR_STATUS
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.arrivedToImporterDate,
										fieldLabel: SDBP.i18n.text.car.order.field.ARRIVED_TO_IMPORTER
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.shippedFromImporterDate,
										fieldLabel: SDBP.i18n.text.car.order.field.SHIPPED_FROM_IMPORTER_DATE
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.plannedInvoiceDate,
										fieldLabel: SDBP.i18n.text.car.order.field.PLANNED_INVOICE_DATE
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.desiredWeekDate,
										fieldLabel: SDBP.i18n.text.car.order.field.DESIRED_WEEK_DATE
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.scheduledWeekDate,
										fieldLabel: SDBP.i18n.text.car.order.field.SCHEDULED_WEEK_DATE
									}
								]
							}
						]
					},
					{
						width: 400,
						items: [
							{
								items: [
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.orderDate,
										fieldLabel: SDBP.i18n.text.car.order.field.ORDER_DATE
									},
									{
										metadata: metadata.orderDealerNumber,
										margin: '0 0 0 ' + (5 + labelWidth)
									},
									{
										metadata: metadata.orderDealerName,
										margin: '5 0 0 ' + (5 + labelWidth)
									}
								]
							},
							{
								items: [
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.sellingContractDate,
										fieldLabel: SDBP.i18n.text.car.order.field.SELLING_CONTRACT_DATE
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.sellingContractReportDate,
										fieldLabel: SDBP.i18n.text.car.order.field.SELLING_CONTRACT_REPORT_DATE
									},
									{
										metadata: metadata.customerNumber,
										fieldLabel: SDBP.i18n.text.car.order.field.CUSTOMER_NUMBER,
									},
									{
										metadata: metadata.customerName,
										fieldLabel: SDBP.i18n.text.car.order.field.CUSTOMER_NAME,
									},
									{
										metadata: metadata.customerCategoryCode,
										fieldLabel: SDBP.i18n.text.car.detail.field.CUSTOMER_CATEGORY,
									}
								]
							},
							{
								xtype: 'bcGridPanel',
								layout: 'fit',
								gridConfig: null,
								style: 'border: 1px solid #b5b8c8; border-radius: 3px;',
								bind: {
									store: '{carOrderStore}'
								},
								autoScroll: true,
								height: 149,
								padding: 0,
								columns: function () {

									const getCol = BC.utils.ClassicGridUtils.getColumnByType,
										fCarEquipmentOTO = SDBP.modelGen.car.CarEquipmentOTOModel.metadata;

									return [{
										xtype: 'rownumberer',
										width: 30
									},
										getCol({
											text: SDBP.i18n.text.car.order.grid.col.PRCODE,
											metadata: fCarEquipmentOTO.prCode,
											width: 80
										}),
										getCol({
											text: SDBP.i18n.text.car.order.grid.col.NAME,
											metadata: fCarEquipmentOTO.name,
											width: 255
										})
									]
								}
							}
						]
					},
					{
						width: 350,
						items: [
							{
								items: [
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.firstRegistrationDate,
										fieldLabel: SDBP.i18n.text.car.order.field.FIRST_REGISTRATION_DATE
									},
									{
										format: BC.utils.DateUtils.formats.DATE_ONLY,
										metadata: metadata.saleReportingDate,
										fieldLabel: SDBP.i18n.text.car.order.field.SALE_REPORTING_DATE
									},
									{
										metadata: metadata.licensePlate,
										fieldLabel: SDBP.i18n.text.car.order.field.LICENSE_PLATE,
									}
								]
							}
						]
					}
				];
			})()
		}
	]
});