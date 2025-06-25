package com.copilot.boot.poem.service;

import com.awesomecopilot.common.lang.vo.Page;
import com.awesomecopilot.common.spring.utils.BeanUtils;
import com.awesomecopilot.orm.dao.CriteriaOperations;
import com.awesomecopilot.orm.dao.EntityOperations;
import com.awesomecopilot.orm.dao.SQLOperations;
import com.copilot.boot.poem.dto.CreatePoetryDTO;
import com.copilot.boot.poem.entity.Poem;
import com.copilot.boot.poem.vo.PoetryVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.awesomecopilot.common.lang.vo.OrderBean.DIRECTION.DESC;

@Service
@RequiredArgsConstructor
public class PoetryService {

    @Autowired
    private EntityOperations entityOperations;

    @Autowired
    private CriteriaOperations criteriaOperations;

    @Autowired
    private SQLOperations sqlOperations;

    @Transactional
    public Poem createPoetry(CreatePoetryDTO request) {
        Poem poetry = BeanUtils.copyProperties(request, Poem.class);
        /*Poetry poetry = new Poetry();
        poetry.setTitle(request.getTitle());
        poetry.setContent(request.getContent());
        poetry.setPoetId(request.getPoetId());
        poetry.setDynasty(request.getDynasty());
        poetry.setType(request.getType());
        poetry.setAnnotation(request.getAnnotation());*/

        return entityOperations.save(poetry);
    }

    @Transactional(readOnly = true)
    public List<PoetryVO> findByAuthor(String author, String content, Page page) {
        List<PoetryVO> results = sqlOperations.query("queryPoems")
                .addParam("author", author)
                .addParam("content", content)
                .page(page)
                .order("create_time", DESC)
                .findList();

        return results;
    }

} 