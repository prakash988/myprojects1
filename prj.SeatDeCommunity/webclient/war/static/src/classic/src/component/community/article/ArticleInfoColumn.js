/**
 * Article info column
 *
 * @author jan.milota
 * @since 25.10.2016
 */
Ext.define('SDSC.component.community.article.ArticleInfoColumn', {
	extend: 'Ext.grid.Column',
	alias: 'widget.sdscArticleInfoColumn',


	requires: [
		'SDSC.EnumMetadata',
		'SDSC.i18n'
	],

	uses: [
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'SDSC.modelGen.community.article.ArticleInfoOTOModel',
		'SDSC.modelGen.community.member.MemberInfoOTOModel'
	],

	width: 400,
	sortable: false,
	hideable: false,
	text: SDSC.i18n.text.KEY19,

	renderer: function (value) {

		if (!value) {
			return '';
		}

		var mMemberInfoOTOModel = SDSC.modelGen.community.member.MemberInfoOTOModel.metadata,
			mArticleInfoOTOModel = SDSC.modelGen.community.article.ArticleInfoOTOModel.metadata,
			author = value.getAuthor(),
			title = value.get(mArticleInfoOTOModel.title.name),
			controller = this.lookupController();

		return '<div style="'
			+ 'float: left;'
			+ 'width: 32px;height: 32px;'
			+ 'margin-right: 10px;'
			+ 'background: url(system/readImage.downmedia'
			+ '?imageId=' + author.get(mMemberInfoOTOModel.memberImageId.name)
			+ '&imageType=' + SDSC.EnumMetadata.resource.ImageType.constants.SMALL.name + ');'
			+ 'background-size: contain;"></div>'
			+ '<div style="overflow: hidden;">'
			+ BC.utils.LinkUtils.generateLink(title, controller.redirectTo.bind(null, value, false), title)
			+ '</div><div>'
			+ SDSC.i18n.text.KEY17 + ' '
			+ BC.utils.LinkUtils.generateLink(author.get(mMemberInfoOTOModel.displayName.name), controller.redirectTo.bind(null, author, false)) + ' '
			+ SDSC.i18n.text.KEY30 + ' '
			+ BC.utils.DateUtils.formatDate(value.get(mArticleInfoOTOModel.createdAt.name), BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds)
			+ '</div>';
	}
});
