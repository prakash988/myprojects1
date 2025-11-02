/**
 * Affected Cars Grid Column
 *
 * @author jaroslav.rulisek
 * @since 04.10.2021
 */


Ext.define('SDBP.component.admin.parameter.AffectedCarsGridColumn', {
	extend: 'Ext.grid.column.Column',
	alias: ['widget.sdbpAffectedCarGridColumn'],

	requires: [
		'BC.utils.RequestUtils',
		'SDBP.i18n'
	],

	config: {
		/** @type {SDBP.EnumMetadata.planning.parameter.PlanningParameterDefinitionType} */
		planningParameterDefinitionType: null
	},

	/**
	 * @cfg {Boolean} stopSelection
	 * Prevent grid selection upon click.
	 * Beware that if you allow for the selection to happen then the selection model will steal
	 * focus from any possible floating window (like a message box) raised in the handler.
	 * This will prevent closing the window when pressing the Escape button since it will no longer
	 * contain a focused component.
	 */
	stopSelection: true,

	producesHTML: true,

	width: 50,
	align: 'center',


	/**
	 * @param {Ext.data.Model} record
	 * @private
	 */
	openList: function (record) {
		SDBP.MainTabPanel.openCarBrowseTab(null, null, null, null, null, this.planningParameterDefinitionType.name, record.getId());
	},

	/**
	 * @override
	 * @inheritDoc
	 */
	defaultRenderer: function (fieldValue, cellValues, record, recordIndex, fullIndex, dataSource, grid) {
		const id = record.getId(),
			value = record.get('affectedCarCount');

		cellValues.tdCls = 'affectedCarsGridColumn';

		if (value == null) {
			const tooltipHtml = 'data-qtip="' + SDBP.i18n.text.component.admin.parameter.affectedCarsGridColumn.CLICKTOSEENUMBER + '"';
			return '<div ' + tooltipHtml + ' class="fas fa-info-circle"></div>';
		} else if (value === -1) {
			return '<div class="x-mask-msg-text"></div>';
		} else {
			const tooltipText = Ext.String.format(SDBP.i18n.text.component.admin.parameter.affectedCarsGridColumn.CLICKTOSHOWLIST, value),
				tooltipHtml = 'data-qtip="' + tooltipText + '"';
			return '<a href="javascript;" ' + tooltipHtml + '>' + value + '</a>';
		}
	},


	/**
	 * @param {Ext.data.Model} record
	 * @param {BC.component.grid.TableView} view
	 * @private
	 */
	readNumbers: function (record, view) {

		const me = this,
			vm = me.lookupViewModel();

		record.set('affectedCarCount', -1);
		view.refreshNode(record);  // to show busy icon

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/planning/readAffectedCarCount.json',
				tContext: vm.get('tContext'),
				params: {
					planningParameterId: record.getId(),
					planningParameterDefinitionType: this.planningParameterDefinitionType
				}
			})
			.then(function (result) {
				const data = result.data;

				if (result.success && data && data.count != null) {
					record.set('affectedCarCount', data.count);
					view.refreshNode(record);  // show result
				}
			})
			.catch(function () {
				record.set('affectedCarCount', null);
				view.refreshNode(record);  // show result
			})
			.done();
	},

	/**
	 * @param {BC.component.grid.TableView} view
	 * @param {Ext.data.Model} record
	 * @private
	 */
	onClick: function (view, record) {
		if (record.isModel) {
			const value = record.get('affectedCarCount');

			if (value == null) {
				this.readNumbers(record, view);  // show result
			} else if (value >= 0) {
				this.openList(record);
			}
		}
	},

	/**
	 * @private
	 * Process and re-fire events routed from the Ext.panel.Table's processEvent method.
	 * Also fires any configured click handlers. By default, cancels the mousedown event
	 * to prevent selection.
	 * Returns the event handler's status to allow canceling of GridView's bubbling process.
	 */
	processEvent: function (type, view, cell, recordIndex, cellIndex, e, record, row) {

		// Flag event to tell SelectionModel not to process it.
		e.stopSelection = this.stopSelection;

		if (type === 'mousedown') {
			e.preventDefault();
		}

		if (type === 'click') {
			e.preventDefault();
			this.onClick(view, record);
		}

		return this.callParent(arguments);
	}
});