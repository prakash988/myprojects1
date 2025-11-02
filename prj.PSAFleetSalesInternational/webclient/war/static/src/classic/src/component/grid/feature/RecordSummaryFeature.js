/**
 * TODO Remove this class permanently when project's dependency lib.Sencha.bc.common will have been updated up 7.5.0+ version
 * @author petr.darbujan
 * @since 05.05.2022
 */
Ext.define('PSAFS.component.grid.feature.RecordSummaryFeature', {
	extend: 'Ext.grid.feature.Summary',
	alias: 'feature.psafsRecordSummaryFeature',

	/**
	 * @event summaryclick
	 * Fired when user clicked into summary row.
	 * @param {Ext.grid.feature.Summary} plugin - this plugin
	 * @param {Ext.grid.column.Column } column - a column into an user clicked on
	 * @param {Ext.data.Record} record - a summary row record
	 * @param {Object} cell
	 * @param {Number} cellIndex
	 * @param {Object} row
	 * @param {Number} rowIndex
	 * @param {Object} e - event
	 * @since 7.5.0
	 */

	/**
	 * @override
	 */
	getSummary: function (store, type, field, group) {

		if (type === 'record') {
			return (store.getSummaryRecord()) ? store.getSummaryRecord().get(field) : '';
		} else {
			if (type) {
				throw 'Invalid summaryType: "' + type + '"  - ' + this.getClassName() + ' allows only the "record" summaryType.'
			}
		}
	},

	mixins: {
		observable: 'Ext.util.Observable'
	},

	relayedEvents: [
		'summaryclick'
	],

	constructor: function (config) {
		var me = this;

		me.callParent(arguments);
		me.mixins.observable.constructor.call(me);
	},

	init: function (grid) {
		var me = this;

		// wire click event to dom cell click
		grid.on({
			afterrender: function () {
				this.mon(this.el, 'click', me.onSummaryCellClick, me, { delegate: '.x-grid-cell' });
			}
		});

		grid.relayEvents(me, me.relayedEvents);
		me.callParent(arguments);
	},

	onSummaryCellClick: function (e, target) {
		var me = this,
			cell = Ext.get(target),
			row = cell.up(me.summaryRowSelector);

		// only execute if this was inside summary row
		// as mentioned in init, there may be a cleaner way to implement this
		if (row) {
			var grid = Ext.getCmp(cell.up('.x-grid').id),
				record = me.summaryRecord,
				cellIndex = cell.dom.cellIndex,
				rowIndex = -1,
				column = grid.getView().getGridColumns()[cellIndex]

			me.fireEvent('summaryclick', me, column, record, cell, cellIndex, row, rowIndex, e);
		}
	},

	renderTFoot: function (values, out) {
		var view = values.view,
			me = view.findFeature('psafsRecordSummaryFeature');

		if (me.showSummaryRow) {
			out.push('<tfoot>');
			me.outputSummaryRecord(me.createSummaryRecord(view), values, out);
			out.push('</tfoot>');
		}
	}

});