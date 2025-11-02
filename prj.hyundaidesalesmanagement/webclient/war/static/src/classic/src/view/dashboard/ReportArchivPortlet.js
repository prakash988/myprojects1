/**
 * Report-Archiv portlet view
 *
 * @author solan
 * @since 24-Jul-19
 */

Ext.define('HDSM.view.dashboard.ReportArchivPortlet', {
	extend: 'BC.component.dashboard.Portlet',
	alias: 'part.hdsmReportArchivPortlet',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.component.form.DisplayField',
		'BC.utils.ClassicGridUtils',
		'Ext.layout.container.VBox',
		'Ext.layout.container.HBox',
		'HDSM.i18n',
		'HDSM.view.dashboard.ReportArchivPortletController',
		'HDSM.view.dashboard.ReportArchivPortletViewModel',
		'HDSM.modelGen.reportarchiv.ReportArchivPortletItemOTOModel'
	],

	uses: [
		'HDSM.view.reportarchiv.browse.ReportArchivBrowseTab'
	],

	viewTemplate: {
		controller: 'hdsmReportArchivPortletController',
		viewModel:{
			type: 'hdsmReportArchivPortletViewModel'
		},

		getReportArchivBrowseTabConfig: function () {
			return {
				xtype: 'hdsmReportArchivBrowseTab'
			};
		},

		collapsible: true,
		resizingTools: true,

		autoHeight: true,
		width: 450,
		minHeight: 360,
		maxHeight: 500,

		title: HDSM.i18n.text.REPORT_ARCHIV,

		items: [{
			xtype: 'container',
			layout: {
				type: 'hbox'
			},
			items: [{
				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: [
					{
						xtype: 'button',
						reference: 'myButton',
						scale: 'portlet',
						iconCls: 'hdsm-dashboard-report-archiv-portlet-button-icon',
						ui: 'hdsm-dashboard-portlet-button',
						width: 130,
						height: 130,
						margin: '5',
						padding: '0',
						handler: 'onButtonClick'
					},
					{
						xtype: 'container',
						layout:{
							type: 'hbox'
						},
						items: [
							{
								xtype: 'button',
								iconCls: 'fa fa-arrow-right',
								cls: 'hdsm-report-archiv-portlet',
								listeners: {
									click: 'onButtonClick'
								}
							},
							{
								xtype: 'container',
								reference: 'zumArchiv',
								width: 130,
								margin: '5 0 10 0',
							}
						]

					},

				]

			}, {

				xtype: 'container',
				layout: {
					type: 'vbox'
				},
				items: [
					{
						xtype: 'bcDisplayField',
						labelWidth: 140,
						margin: '15 0 20 8',
						cls: 'hdsm-report-archiv-portlet-title',
						fieldLabel: HDSM.i18n.text.HERUNTERLADEN
					},
					{
						xtype: 'bcGridPanel',
						cls: 'hdsm-report-archiv-portlet-table',
						margin: '0 0 0 5',
						width: 280,
						sortable: false,
						border: false,
						hideHeaders: true,
						trackMouseOver: false,
						rowLines: false,
						stripeRows: false,
						disableSelection: true,
						bind: {
							store: '{reportArchiveGridStore}',
						},
						columns: function () {
							const getCol = BC.utils.ClassicGridUtils.getColumnByType;
							const metaData = HDSM.modelGen.reportarchiv.ReportArchivPortletItemOTOModel.metadata;
							return [
								getCol({
									text: metaData.reportTypName.name,
									metadata: metaData.reportTypName,
									width: 100,
									renderer: 'onReportArchivePortletTextRenderer'
								}),
								getCol({
									text: metaData.erstelltDatum.name,
									width: 180,
									metadata: metaData.erstelltDatum,
									renderer: 'onReportArchivePortletDateRenderer'
								})
							];

						}
					}
				]
			}]
		}
		]
	}

})
;
