/**
 * MultiSelectorSearch
 *
 * @author Vivek.gn
 * @since 24-11-2020
 */
Ext.define('PSAFS.component.form.panel.MultiSelectorSearch', {
    extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.psafsMultiSelectorSearch',

	requires: [
		'Ext.util.Filter'
	],

	search: function(text) {
		var me = this,
			filter = me.searchFilter,
			filters = me.getSearchStore().getFilters();

		if (text) {
			filters.beginUpdate();

			if (filter) {
				filter.setValue(text);
			}
			else {
				me.searchFilter = filter = new Ext.util.Filter({
					id: 'search',
					property: me.field,
					anyMatch: true,
					value: text
				});
			}

			filters.add(filter);

			filters.endUpdate();
		}
		else if (filter) {
			filters.remove(filter);
		}
	}
});