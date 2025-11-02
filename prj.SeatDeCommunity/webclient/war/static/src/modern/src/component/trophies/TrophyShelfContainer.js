/**
 *
 * @author adam.dressler
 * @since 17.06.2019
 */
Ext.define('SDSC.component.trophies.TrophyShelfContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscTrophyShelfContainer',

	requires: [
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.trophies.TrophyImageBox'
	],

	margin: '20 15 0 15',

	config: {
		isFirstShelf: false,
		trophies: []
	},

	applyIsFirstShelf: function (isFirstShelf) {
		var me = this,
			addCls = function () {
				if (isFirstShelf) {
					me.items.items[0].addCls('shelf1')
				} else {
					me.items.items[0].addCls('shelf2')
				}
			};

		if (me.isPainted()) {
			addCls();
		} else {
			me.on('painted', addCls, me, { single: true });
		}
	},

	applyTrophies: function (trophies) {
		var me = this,
			addTrophies = function () {
				me.items.items[0].removeAll();
				trophies.forEach(function (trophy, index) {
					me.items.items[0].add({
						xtype: 'sdscTrophyImageBox',
						trophy: trophy,
						height: trophy.height,
						width: trophy.width,
						imageId: trophy.imageInfo.imageId,
						trophyStepId: trophy.trophyStepId,
						trophyName: trophy.trophyTitle,
						isGray: !trophy.won
					})
				});
			};

		if (me.isPainted()) {
			addTrophies();
		} else {
			me.on('painted', addTrophies, me, { single: true });
		}
	},

	layout: 'vbox',

	items: [
		{
			layout: {
				type: 'hbox',
				pack: 'space-around'
			},
			cls: 'shelf1 trophy-shelf'
		}
	]
});