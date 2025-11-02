/**
 * planer detail body
 *
 * @author Ladislav Solana
 * @since 06-Feb-19
 */
Ext.define('HDSM.view.planer.detail.PlanerDetailBody', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmPlanerDetailBody',

	requires: [
		'BC.modelGen.MessageOTOModel',
		'BC.view.tab.SlaveTabPanel',
		'BCSCH.SchedulerPanel',
		'Ext.data.Store',
		'Ext.form.Label',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.modelGen.planer.detail.PlanerUebersichtResourceOTOModel',
		'HDSM.view.meinefzg.browse.MeineFzgBrowseTab',
		'HDSM.view.planer.detail.PlanerDetailBodyController',
		'HDSM.view.planer.detail.PlanerDetailBodyViewModel',
		'Sch.plugin.Lines'
	],

	controller: 'hdsmPlanerDetailBodyController',
	viewModel: { type: 'hdsmPlanerDetailBodyViewModel' },

	listeners: {
		refresh: 'onRefresh'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	config: {
		meineFzgBrowseTabConfig: {
			xtype: 'hdsmMeineFzgBrowseTab'
		}
	},

	items: [
		{
			xtype: 'bcSlaveTabPanel',
			reference: 'slaveTabPanel',
			cls: 'arrows-fix', // quick fix
			height: 36,
			bind: {
				activeTab: '{subTabIndex}',
				behavior: '{planerDataBehavior}',
				hidden: '{!hasPlanerData}'
			},
			items: [/* will be added dynamically according server data */],
			listeners: {
				tabchange: 'onSlaveTabChange'
			}
		}, {
			xtype: 'bcschSchedulerPanel',
			reference: 'PlanerSchedulerGrid',
			cls: 'bc-sch vfw-planer',
			height: 100, // it is overwritten by binding, but it must be something here, otherwise some error with layout

			// Setup view configuration (initial configuration, it is set dynamically on each load of planer data)
			autoAdjustTimeAxis: false,
			startDate: new Date(2019, 0, 1),
			endDate: new Date(2019, 11, 31),

			viewPreset: 'bcmonthview',
			rowHeight: 42,

			enableEventDragDrop: false,
			enableDragCreation: false,

			listeners: {
				eventdblclick: 'onEventDblClick'
			},

			// Setup your static columns
			columns: [
				{
					text: HDSM.i18n.text.lw.field.label.MODEL,
					menuDisabled: true,
					sortable: false,
					resizable: false,
					width: 230,
					dataIndex: HDSM.modelGen.planer.detail.PlanerUebersichtResourceOTOModel.metadata.name.name,
					cell: {
						encodeHtml: false
					},
					renderer: 'uebersichtRenderer'
				},
				{
					text: HDSM.i18n.text.ANZAHL,
					menuDisabled: true,
					columns: [
						{
							text: HDSM.i18n.text.MIND_,
							menuDisabled: true,
							sortable: false,
							resizable: false,
							// keep synchronized with vm.data.anzahlColumnWidthMind
							width: 60,
							renderer: 'mindAnzahlRenderer',
							align: 'end',
							// column is hidden by default, show logic is handled in controller method switchGridColumns
							hidden: true
						},
						{
							menuDisabled: true,
							sortable: false,
							resizable: false,
							// keep synchronized with vm.data.anzahlColumnWidthDate
							width: 80,
							bind: {
								text: '{dateAnzahlText}'
							},
							renderer: 'aktuelleAnzahlRenderer',
							align: 'end',
							// column is hidden by default, show logic is handled in controller method switchGridColumns
							hidden: true
						}
					]
				}
			],

			/**
			 * Attributes are applied from an JSON object which is created and returned from eventRenderer
			 * function. This template is used as a body of event box.
			 */
			eventBodyTemplate: '<div style="margin-left:{marginLeft}px;" class="body-template"></div>',

			plugins: [
				{
					ptype: 'scheduler_lines',
					store: new Ext.data.Store({
						type: 'store',
						fields: ['Date', 'Text']
						// data is loaded dynamically
					})
				}
			],

			eventRenderer: function (eventRec, resourceRec, tplData) {
				tplData.style = 'color:white; background-color:' + eventRec.get('BgColor');

				if (eventRec.get('BgCls')) {
					tplData.cls = eventRec.get('BgCls');
				}

				// we need to centre an event-icon (if is used in an event-class; e.g. "warning" or "car" for an exception-event)
				if (eventRec.get('EventIconWidth')) {
					eventRec.set('marginLeft', (tplData.width - eventRec.get('EventIconWidth')) / 2);
				}

				// it has to be the silent commit otherwise problem with opening the Exception dialog
				eventRec.commit(true);
				return eventRec.getData();
			},

			bind: {
				behavior: '{planerDataBehavior}',
				hidden: '{!hasPlanerData}',
				resourceStore: '{schedulerResourceStore}',
				eventStore: '{schedulerEventStore}',
				height: '{gesamtHeight}'
			}
		},
		{
			xtype: 'bcschSchedulerPanel',
			reference: 'PlanerSchedulerGrid2',
			cls: 'bc-sch vfw-planer',
			flex: 1,

			// Setup view configuration (initial configuration, it is set dynamically on each load of planer data)
			autoAdjustTimeAxis: false,
			startDate: new Date(2019, 0, 1),
			endDate: new Date(2019, 11, 31),

			viewPreset: 'bcmonthview',
			rowHeight: 42,

			enableEventDragDrop: false,
			enableDragCreation: false,
			hideHeaders: true,

			listeners: {
				eventdblclick: 'onEventDblClick',
				rowdblclick: 'onRowDblClick'
			},

			// Setup your static columns
			columns: [
				{
					text: HDSM.i18n.text.lw.field.label.MODEL,
					menuDisabled: true,
					sortable: false,
					width: 230,
					dataIndex: HDSM.modelGen.planer.detail.PlanerUebersichtResourceOTOModel.metadata.name.name,
					cell: {
						encodeHtml: false
					},
					renderer: 'uebersichtRenderer'
				},
				{
					text: HDSM.i18n.text.ANZAHL,
					columns: [
						{
							text: HDSM.i18n.text.MIND_,
							menuDisabled: true,
							sortable: false,
							// keep synchronized with vm.data.anzahlColumnWidthMind
							width: 60,
							renderer: 'mindAnzahlRenderer',
							align: 'end',
							// column is hidden by default, show logic is handled in controller method switchGridColumns
							hidden: true
						},
						{
							menuDisabled: true,
							sortable: false,
							// keep synchronized with vm.data.anzahlColumnWidthDate
							width: 80,
							bind: {
								text: '{dateAnzahlText}'
							},
							renderer: 'aktuelleAnzahlRenderer',
							align: 'end',
							// column is hidden by default, show logic is handled in controller method switchGridColumns
							hidden: true
						}
					]
				}
			],

			/**
			 * Attributes are applied from an JSON object which is created and returned from eventRenderer
			 * function. This template is used as a body of event box.
			 */
			eventBodyTemplate: '<div style="margin-left:{marginLeft}px;" class="body-template"></div>',

			plugins: [
				{
					ptype: 'scheduler_lines',
					reference: 'secondPlugin',
					store: new Ext.data.Store({
						type: 'store',
						fields: ['Date', 'Text']
						// data is loaded dynamically
					})
				}
			],

			eventRenderer: function (eventRec, resourceRec, tplData) {
				tplData.style = 'color:white; background-color:' + eventRec.get('BgColor');

				if (eventRec.get('BgCls')) {
					tplData.cls = eventRec.get('BgCls');
				}

				// we need to centre an event-icon (if is used in an event-class; e.g. "warning" or "car" for an exception-event)
				if (eventRec.get('EventIconWidth')) {
					eventRec.set('marginLeft', (tplData.width - eventRec.get('EventIconWidth')) / 2);
				}

				// it has to be the silent commit otherwise problem with opening the Exception dialog
				eventRec.commit(true);
				return eventRec.getData();
			},

			bind: {
				behavior: '{planerDataBehavior}',
				hidden: '{!hasPlanerData}',
				resourceStore: '{schedulerResourceStore2}',
				eventStore: '{schedulerEventStore2}'
			}
		},
		{
			xtype: 'label',
			margin: '5 10 10 10',
			width: '100%',
			bind: {
				behavior: '{planerDataMessageBehavior}',
				text: '{schedulerDataMessage.' + BC.modelGen.MessageOTOModel.metadata.text.name + '}',
			}
		}
	]
});
