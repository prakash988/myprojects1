/**
 * Paging toolbar component.
 *
 * @author jan.milota
 * @since 24.10.2016
 */
Ext.define('SDSC.component.common.PagingToolbar', {
	extend: 'Ext.toolbar.Paging',
	alias: 'widget.sdscPagingToolbar',

	maskTargetSelector: null,

	getPagingItems: function () {
		var items = this.callParent(arguments);
		// Remove 2 last items from the array
		items.pop();
		items.pop();
		return items;
	},

	listeners: {
		beforechange: 'onBeforeChange',
		scope: 'this'
	},

	onBeforeChange: function (me) {
		var maskTarget = me.up(me.maskTargetSelector);
		maskTarget.setLoading();
		me.store.on({ load: maskTarget.setLoading.bind(maskTarget, false), single: true });
	}
});