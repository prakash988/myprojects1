/**
 * Customer Contact frequency report dialog
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.customerPerformance.CustomerPerformanceReport', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerPerformanceReport',

	singleton: true,

	requires: [
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.report.customerPerformance.CustomerPerformanceReportController',
		'PSAFS.view.report.customerPerformance.CustomerPerformanceReportViewModel'
	],

	useDefaultPadding: true,
	validateOnShow: true,

	listeners: {
		beforeshow: 'onDlgShow'
	},

	defaultContext: 'mandant',

	viewModel: { type: 'psafsCustomerPerformanceReportViewModel' },
	controller: 'psafsCustomerPerformanceReportController',

	title: PSAFS.i18n.text.admin.reports.title.CUSTOMERPEFORMANCEREPORT, // Performance-Übersicht nach Prämienträgen

	width: 325,
	height: 145,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonGenerate({
				handler: 'onGenerate',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancel'
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.report.field.label.EVALUATIONYEAR,
				allowBlank: false,
				name: 'evaluationYearCombo',
				forceSelection: true,
				editable: false,
				bind: {
					store: '{evaluationYearStore}',
					selection: '{evaluationYearSelection}'
				}
			},
			{
				html: PSAFS.i18n.text.admin.reports.label.CUSTOMERPERFORMANCEINFO
			}
		]
	}
});
