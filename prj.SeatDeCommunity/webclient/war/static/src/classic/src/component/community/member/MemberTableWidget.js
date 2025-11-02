/**
 * Member table widget.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.component.community.member.MemberTableWidget', {
	extend: 'SDSC.component.common.AbstractListWidget',
	alias: 'widget.sdscMemberTableWidget',

	mixins: ['Ext.util.StoreHolder'],

	requires: [
		'Ext.layout.container.Table'
	],

	uses: [
		'BC.EnumMetadata',
		'Ext.container.Container',
		'Ext.tip.ToolTip',
		'SDSC.EnumMetadata',
		'SDSC.component.community.member.MemberImageBox',
		'SDSC.modelGen.community.member.MemberItemOTOModel'
	],

	config: {
		/**
		 * @cfg {String} imageType {@link SDSC.EnumMetadata.resource.ImageType.constants}
		 */
		imageType: SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name,
		/**
		 * @cfg {Number} imageSize
		 */
		imageSize: 128
	},

	scrollable: true,

	layout: {
		type: 'table'
	},

	/**
	 * @override
	 * @inheritDoc
	 */
	onResize: function () {
		this.callParent(arguments);
		this.recalculateLayout();
		this.updateLayout();
	},


	/**
	 * @protected
	 */
	recalculateLayout: function () {

		var layout = this.getLayout(),
			cellWidth = this.getImageSize(),
			//reserveScrollbar : true - there is reserved space for scrollbar
			scrollbarSize = Ext.getScrollbarSize(),
			tableWidth = this.getWidth() - scrollbarSize.width,
			rowSize = (tableWidth / cellWidth) - 1 >> 0,
			cellSpacing = (tableWidth - rowSize * cellWidth) / (rowSize + 1) >> 0;

		layout.table.set({ cellspacing: cellSpacing });
		layout.columns = rowSize;

		return rowSize;
	},

	/**
	 * @protected
	 */
	getRecordComponent: function (record) {

		var me = this,
			mMemberItemOTOModel = SDSC.modelGen.community.member.MemberItemOTOModel.metadata,
			viewMemberPermissionLevel = record.get(mMemberItemOTOModel.memberViewingPermissionLevel.name),
			isPossibleToViewMember = BC.EnumMetadata.permissionLevel.constants.ENABLED.name === viewMemberPermissionLevel,
			imageType = this.getImageType(),
			size = this.getImageSize(),
			imageBox = Ext.widget({
				xtype: 'sdscMemberImageBox',
				member: record,
				imageType: imageType,
				imageSize: size
			});

		this.relayEvents(imageBox, ['contactAccepted', 'contactRefused']);

		return {
			xtype: 'container',
			width: size,
			style: {
				cursor: isPossibleToViewMember ? 'pointer' : 'auto',
				backgroundColor: '#fff',
				border: '1px solid #000'
			},
			listeners: {
				click: {
					fn: function () {
						if (isPossibleToViewMember) {
							me.lookupController().redirectTo(record, false);
						}
					},
					element: 'el'
				}
			},
			layout: 'vbox',
			items: [imageBox,
				{
					xtype: 'container',
					layout: 'vbox',
					width: size,
					items: [{
						xtype: 'box',
						margin: '3 0 0 5',
						style: { fontWeight: 'bold' },
						html: record.get(mMemberItemOTOModel.firstName.name)
					}, {
						xtype: 'box',
						margin: '0 0 0 5',
						style: { fontWeight: 'bold' },
						html: record.get(mMemberItemOTOModel.lastName.name)
					}],
					listeners: {
						afterrender: function (c) {

							var displayName = record.get(mMemberItemOTOModel.displayName.name),
								hobby = record.get(mMemberItemOTOModel.hobbyDescription.name),
								signature = record.get(mMemberItemOTOModel.signature.name),
								html = '';

							html += '<strong>';
							html += displayName;
							html += '</strong><br>';

							if (hobby) {
								html += '<strong>' + SDSC.i18n.text.KEY44 + '<br></strong>';
								html += hobby;
								html += '<br>'
							}
							if (signature) {
								html += '<strong>' + SDSC.i18n.text.KEY78 + '<br></strong>';
								html += signature;
								html += '<br>'
							}

							Ext.create('Ext.tip.ToolTip', {
								target: c,
								html: html
							});
						}
					}
				}
			]
		};
	}
});
