/**
 * Report Archive browse tab
 *
 * @author vladislav.kostka
 * @since 24. 7. 2019
 */
Ext.define('HDSM.view.reportarchiv.browse.ReportArchivBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmReportArchivBrowseTab',

	requires: [
		'BC.component.grid.BrowseGridPanel',
		'BC.EnumMetadata',
		'BC.utils.ClassicGridUtils',
		'BC.component.form.KeyValueCombo',
		'BC.utils.ComponentConstants',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.i18n',
		'HDSM.modelGen.reportarchiv.ReportArchivItemOTOModel',
		'HDSM.modelGen.reportarchiv.ReportArchivOTOModel'
	],

	uses: [
		'HDSM.view.reportarchiv.browse.ReportArchivBrowseTabViewController',
		'HDSM.view.reportarchiv.browse.ReportArchivBrowseTabViewModel',
	],

	controller: 'hdsmReportArchivBrowseTabViewController',
	viewModel: {
		type: 'hdsmReportArchivBrowseTabViewModel'
	},

	title: HDSM.i18n.text.REPORT_ARCHIV,

	bbar: [
		'->',
		{
			text: HDSM.i18n.text.REPORT_HERUNTERLADEN,
			listeners: {
				click: 'downloadDocument'
			},
			disabled: true,
			modeBehavior: undefined,
			bind: {
				disabled: '{!currentRecord}'
			}
		},
		'-'
	],

	layout: 'fit',

	bodyPadding: '0 0 0 7',

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{currentRecord}',
				gridConfig: '{gridConfigCode}'
			},
			exportConfig: {
				permissionFieldName: HDSM.modelGen.reportarchiv.ReportArchivOTOModel.metadata.reportArchivListExportPermissionLevel.name
			},
			flex: 1,
			listeners: {
				itemdblclick: 'downloadDocument',
			},
			columns: function () {

				const metaData = HDSM.modelGen.reportarchiv.ReportArchivItemOTOModel.metadata;
				const getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [

					getCol({
						text: HDSM.i18n.text.REPORTTYP,
						tooltip: HDSM.i18n.text.REPORTTYP,
						cellTooltip: true,
						metadata: metaData.reportTyp,
						filter: {
							xtype: 'bcKeyValueCombo',
							//operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name,
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							addEmptyValue: false,
							defaultValue: null,
							editable: false,
							bind: {
								store: '{reportTypStore}'
							},
							listConfig: {
								minWidth: 240
							},
							listeners: {
								select: (combo) => {
									// select event is called only when item is selected
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.EQUALS.name;
								},
								change: (combo) => {
									// change event is called on text change and before item is selected (select event)
									// Hence in case when item is selected, the select event handler will override combo.operator
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name;
								}
							},
							getSubmitValue: function () {
								const rawValue = this.getRawValue();
								return rawValue;
							}
						}
					}),

					getCol({
						text: HDSM.i18n.text.DATENSTAND,
						tooltip: HDSM.i18n.text.DATENSTAND,
						cellTooltip: true,
						metadata: metaData.datenstand,
						format: BC.utils.ComponentConstants.dateFormat.dateTime
					}),

					getCol({
						text: HDSM.i18n.text.AUSGEFUHRT_AM,
						tooltip: HDSM.i18n.text.AUSGEFUHRT_AM,
						cellTooltip: true,
						metadata: metaData.ausgefuhrtAm,
						format: BC.utils.ComponentConstants.dateFormat.dateTime
					}),

					getCol({
						text: HDSM.i18n.text.AUSGEFUHRT_DURCH,
						tooltip: HDSM.i18n.text.AUSGEFUHRT_DURCH,
						cellTooltip: true,
						metadata: metaData.ausgefuhrtDurch
					}),

					getCol({
						text: HDSM.i18n.text.ROLLE_SMS,
						tooltip: HDSM.i18n.text.ROLLE_SMS,
						cellTooltip: true,
						metadata: metaData.rolleBezeichnung,
						filter: {
							xtype: 'bcKeyValueCombo',
							//operator: BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name,
							operator: BC.EnumMetadata.comparisonOperator.constants.EQUALS.name,
							bind: {
								store: '{rollenStore}'
							},
							listConfig: {
								minWidth: 240
							},
							listeners: {
								select: (combo) => {
									// select event is called only when item is selected
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.EQUALS.name;
								},
								change: (combo) => {
									// change event is called on text change and before item is selected (select event)
									// Hence in case when item is selected, the select event handler will override combo.operator
									combo.operator = BC.EnumMetadata.comparisonOperator.constants.STARTS_WITH.name;
								}
							},
							getSubmitValue: function () {
								const rawValue = this.getRawValue();
								return rawValue;
							}
						}
					}),

					getCol({
						text: HDSM.i18n.text.PARAMETER,
						tooltip: HDSM.i18n.text.PARAMETER,
						cellTooltip: true,
						metadata: metaData.parameter
					}),
					getCol({
						text: HDSM.i18n.text.PARAMETER_BESCHREIBUNG,
						tooltip: HDSM.i18n.text.PARAMETER_BESCHREIBUNG,
						cellTooltip: true,
						metadata: metaData.parameterBeschreibung
					}),

				]
			}
		}
	]
});
