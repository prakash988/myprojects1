/**
 * Customer Contact frequency report dialog
 *
 * @author adam.dressler
 * @since 03.01.2018
 */
Ext.define('PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReport', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsUserLoginStatisticsReport',

	singleton: true,

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DateField',
		'BC.component.form.KeyValueCombo',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel',
		'PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReportController',
		'PSAFS.view.report.userLoginStatistics.UserLoginStatisticsReportViewModel'
	],

	useDefaultPadding: true,

	listeners: {
		show: 'onDlgShow',
		afterrender: 'onAfterRender'
	},

	viewModel: { type: 'psafsUserLoginStatisticsReportViewModel' },
	controller: 'psafsUserLoginStatisticsReportController',
	defaultContext: 'mandant',

	title: PSAFS.i18n.text.admin.reports.title.USERLOGINSTATISTICSSETUP, //"Zugriffsstatistik - Generationseinstellung"

	height: 250,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'loginStatisticsData',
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
		defaults: {
			labelWidth: 120,
			defaults: {
				labelWidth: 120
			}
		},

		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.USERGROUPS,
				metadata: PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata.userRole,
				editable: true,
				required: true,
				allowBlank: false,
				queryMode: 'local',
				minChars: 1,
				queryParam: 'query',
				bind: {
					store: '{kamStore}'
				},
				forceSelection: true
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.ONLYACTIVEUSERS,
				metadata: PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata.onlyActiveUsers
			},
			{
				xtype: 'bcCheckBox',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.ATLEASTONEACTION,
				metadata: PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata.atLeastOneAction
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATEFROM,
				metadata: PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata.dateFrom,
				reference: 'dateFrom',
				bindOn: 'both',
				allowBlank: false,
				bind: {
					minValue: '{minDateFrom}',
					maxValue: '{maxDateTo}'
				}
			},
			{
				xtype: 'bcDateField',
				fieldLabel: PSAFS.i18n.text.admin.reports.field.label.DATETO,
				metadata: PSAFS.modelGen.admin.report.UserLoginStatisticsReportFilterITOModel.metadata.dateTo,
				reference: 'dateTo',
				bindOn: 'both',
				allowBlank: false,
				bind: {
					minValue: '{loginStatisticsRecord.dateFrom}',
					maxValue: '{maxDateTo}'
				}
			}
		]
	}
});