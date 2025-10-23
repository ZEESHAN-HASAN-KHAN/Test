package com.example.resumeRoast.repository;

import com.example.resumeRoast.model.Roast;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;


@org.springframework.stereotype.Repository
public class Repository implements JpaRepository<Roast,Long> {
    @Override
    public void flush() {

    }

    @Override
    public <S extends Roast> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends Roast> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<Roast> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public Roast getOne(Long aLong) {
        return null;
    }

    @Override
    public Roast getById(Long aLong) {
        return null;
    }

    @Override
    public Roast getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends Roast> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends Roast> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends Roast> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends Roast> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends Roast> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends Roast> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends Roast, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends Roast> S save(S entity) {
        return null;
    }

    @Override
    public <S extends Roast> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<Roast> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<Roast> findAll() {
        return List.of();
    }

    @Override
    public List<Roast> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(Roast entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends Roast> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<Roast> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<Roast> findAll(Pageable pageable) {
        return null;
    }
}
