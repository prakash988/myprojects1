Ext.define('HDSM.view.admin.test.BasicGrid', {
	extend: 'Ext.grid.Panel',
	alias: 'widget.hdsmBasicGrid',
	xtype: 'array-grid',
	controller: 'hdsmBasicgrid',

	requires: [
		'HDSM.view.admin.test.BasicGridController',
		'Ext.ProgressBarWidget',
		'Ext.ux.Gauge',
		'Ext.grid.column.Widget',
		'Ext.grid.column.Number'
	],

	title: 'Monitor VolumeBonus - 2019',
	width: 750,
	height: 300,

	collapsible: true,
	animCollapse: false,
	columnLines: true,
	enableLocking: true,
	store: {
		data: [
			{
				quartal: 1,
				name: 'Quartal1 (Abschlag)',
				ziel: '120',
				ist: '122',
				zielrereichung: 1,
				bonussatz: 0.28,
				hep: '7.528,80€',
				bonus: '596.12€',
				color: '#F8A693',
				fakturiert: '86 EH',
				hepgesamt: '1.168.417,50 €',
				bonuserreicht: '30.963,64 €'
			},
			{
				quartal: 2,
				name: 'Quartal2 (Abschlag)',
				ziel: '120',
				ist: '125',
				zielrereichung: 1.017,
				bonussatz: 0.28,
				hep: '17.387,60€',
				bonus: '381.45€',
				color: '#ADF8BD',
				fakturiert: '96 EH (bisher)',
				hepgesamt: '1.381.417,50 € (bisher)',
				bonuserreicht: '36.962,64 € (bisher)'
			},
			// {
			// 	quartal: 2,
			// 	name: '',
			// 	ziel: 120,
			// 	ist: 120,
			// 	zielrereichung: 1.017,
			// 	bonussatz: 0.28,
			// 	hep: 1350560,
			// 	bonus: 360.45,
			// 	color: '#F8A693'
			// },
			// {
			// 	quartal: 2,
			// 	name: '',
			// 	ziel: 120,
			// 	ist: 120,
			// 	zielrereichung: 1.017,
			// 	bonussatz: 0.28,
			// 	hep: 1350560,
			// 	bonus: 360.45,
			// 	color: '#F8A693'
			// },
			{
				quartal: 3,
				name: 'Quartal3 (Abschlag)',
				ziel: '120',
				ist: '',
				zielrereichung: 0.25,
				bonussatz: 0.28,
				hep: 1350560,
				bonus: 360.45,
				color: '#cdcdcd',
				fakturiert: '',
				hepgesamt: '',
				bonuserreicht: ''
			},
			{
				quartal: 4,
				name: 'Gesamt 2019',
				ziel: 440,
				ist: '',
				zielrereichung: 0,
				bonussatz: 0.28,
				hep: '13.505,60€',
				bonus: '360,45 €',
				color: 'white',
				fakturiert: '182 EH (bisher)',
				hepgesamt: '1.549.591,58 € (bisher)',
				bonuserreicht: ''
			},
		]
	},

	columns: [{
		text: "",
		dataIndex: 'name',
		width: 200,
		renderer: 'cellRenderer'
	}, {
		text: "Ziel",
		width: 100,
		dataIndex: 'ziel',
		renderer: 'cellRenderer',
		xtype: 'numbercolumn'
	}, {
		text: "Ist",
		width: 100,
		dataIndex: 'ist',
		renderer: 'cellRenderer',
		xtype: 'numbercolumn',
	}, {
		text: "% Zielrereichung",
		width: 100,
		dataIndex: 'zielrereichung',
		renderer: 'cellRenderer',
		xtype: 'widgetcolumn',
		widget: {
			bind: '{record.zielrereichung}',
			xtype: 'progressbarwidget',
			textTpl: [
				'{percent:number("0")}%'
			]
		}
	}, {
		text: "% BonusSatz",
		width: 200,
		dataIndex: 'bonussatz',
		renderer: 'cellRenderer',
		xtype: 'widgetcolumn',
		widget: {
			bind: '{record.bonussatz}',
			xtype: 'progressbarwidget',
			textTpl: [
				'{percent:number("0")}%'
			]
		}
		// widget: {
		// 	xtype: 'gauge',
		// 	width: 100,
		// 	fieldLabel: 'Value',
		// 	//labelWidth: 60,
		// 	bind: '{record.bonussatz}',
		// 	publishOnComplete: false
		// }
	}, {
		text: "HEP",
		width: 100,
		dataIndex: 'hep',
		renderer: 'cellRenderer'
	}, {
		text: "Bonus je KFZ",
		width: 100,
		dataIndex: 'bonus',
		renderer: 'cellRenderer'
	}, {
		text: "Fakturiert",
		width: 200,
		dataIndex: 'fakturiert',
		renderer: 'cellRenderer'
	}, {
		text: "Hep gesamt",
		width: 200,
		dataIndex: 'hepgesamt',
		renderer: 'cellRenderer'
	}, {
		text: "Bonuserreicht",
		width: 200,
		dataIndex: 'bonuserreicht',
		renderer: 'cellRenderer'
	}],

	plugins: {
		rowexpander: {
			rowBodyTpl: new Ext.XTemplate(
				'<div style="color: #F8A693;">',
				'<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>132</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>+10</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>110%</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>2.70%</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>14.387,23 €</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>388,45 €</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<br />',
				'<span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>144</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>+22</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>120%</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>2.75%</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>14.387,23 €</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'<span style="width:100px;"><b>395,45 €</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</span>',
				'</div>',
			)
		},
		// rowwidget: {
		// 	widget: {
		// 		xtype: 'gauge',
		// 		width: 200,
		// 		//fieldLabel: 'Value',
		// 		labelWidth: 60,
		// 		bind: '{record.bonussatz * 100}',
		// 		publishOnComplete: false,
		// 		// valueStyle: {
		// 		// 	display: 'none'
		// 		// },
		// 		needle: {
		// 			outerRadius: '100%'
		// 		},
		// 	}
		// }
	},

});