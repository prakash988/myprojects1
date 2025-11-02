/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumInfoModel', {
	extend: 'SDSC.modelGen.community.forum.ForumInfoOTOModel',

	requires: [
		'SDSC.modelGen.community.forum.ForumInfoOTOModel'
	],

	uses: [
		'Ext.util.Base64'
	],

	toUrl: function () {
		return 'forum/' + Ext.util.Base64.encode(Ext.JSON.encode({ forumId: this.getId() }));
	},

	idProperty: SDSC.modelGen.community.forum.ForumInfoOTOModel.metadata.forumId.name
});